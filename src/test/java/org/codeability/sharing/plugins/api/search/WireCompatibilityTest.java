package org.codeability.sharing.plugins.api.search;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.codeability.sharing.plugins.api.SharingPluginConfig;
import org.codeability.sharing.plugins.api.ShoppingBasket;
import org.codeability.sharing.plugins.api.search.util.ExerciseId;
import org.junit.jupiter.api.Test;

import tools.jackson.databind.DatabindException;
import tools.jackson.databind.json.JsonMapper;

class WireCompatibilityTest {

    private static final JsonMapper JSON = JsonMapper.builder().build();

    @Test
    void basketMatchesPublished121() throws IOException {
        String fixture = fixture("basket.json");
        ShoppingBasket basket = JSON.readValue(fixture, ShoppingBasket.class);
        SearchResultDTO exercise = basket.exerciseInfo().getFirst();

        assertEquals(1760000000000L, basket.tokenValidUntil());
        assertEquals("[42]lists", exercise.exerciseId());
        assertEquals("Wörter und Listen", exercise.metadata().title());
        assertEquals("https://git.example.org/exercises/lists", exercise.metadata().repositoryURL());

        assertEquals(42, exercise.project().id());
        assertEquals(ProjectVisibility.INTERNAL, exercise.project().visibility());
        assertEquals(Instant.parse("2025-10-02T11:22:33.123Z"), exercise.project().lastActivityAt());
        assertEquals(Instant.parse("2025-10-02T11:23:33Z"), exercise.file().indexingDate());
        assertNull(exercise.file().lastActivityAt());
        assertJsonEquals(fixture, JSON.writeValueAsString(basket));
    }

    @Test
    void pluginAndSearchRequestMatchPublished121() throws IOException {
        String plugin = fixture("plugin.json");
        String searchRequest = fixture("search-request.json");

        assertJsonEquals(plugin, JSON.writeValueAsString(JSON.readValue(plugin, SharingPluginConfig.class)));
        assertJsonEquals(searchRequest, JSON.writeValueAsString(JSON.readValue(searchRequest, SearchRequestDTO.class)));
        assertEquals("0.1", JSON.readValue("{}", SharingPluginConfig.class).version());
        assertEquals(0L, JSON.readValue("{}", ShoppingBasket.class).tokenValidUntil());
    }

    @Test
    void visibilityMatchesPublished121() {
        assertVisibility(ProjectVisibility.PRIVATE, "private");
        assertVisibility(ProjectVisibility.PUBLIC, "public");
        assertVisibility(ProjectVisibility.INTERNAL, "internal");
        for (String value : new String[]{"\"PUBLIC\"", "\"future\"", "1", "null"}) {
            assertNull(JSON.readValue("{\"visibility\":" + value + "}", GitProjectDTO.class).visibility());
        }
    }

    @Test
    void readsLegacyTimestamps() {
        var exercise = JSON.readValue("""
                {
                  "project": {"last_activity_at": "2025-10-02T11:22:33.123"},
                  "file": {"indexing_date": [2025,10,2,11,22,33,123], "last_activity_at": []}
                }
                """, SearchResultDTO.class);
        assertEquals(Instant.parse("2025-10-02T11:22:33.123Z"), exercise.project().lastActivityAt());
        assertEquals(Instant.parse("2025-10-02T11:22:33.000000123Z"), exercise.file().indexingDate());
        assertNull(exercise.file().lastActivityAt());
        var blankTimestamp = JSON.readValue("{\"last_activity_at\":\"\"}", GitProjectDTO.class);
        assertNull(blankTimestamp.lastActivityAt());
        assertThrows(DatabindException.class, () -> JSON.readValue("{\"last_activity_at\":0}", GitProjectDTO.class));
        assertThrows(DatabindException.class, () -> JSON.readValue("{\"last_activity_at\":\"bad-date\"}", GitProjectDTO.class));
        assertThrows(DatabindException.class,
                () -> JSON.readValue("{\"last_activity_at\":\"2025-10-02T11:22:33+02:00\"}", GitProjectDTO.class));
    }

    @Test
    void readsExerciseIdScalarForms() {
        ExerciseId oldFormat = JSON.readValue("\"42:/lists\"", ExerciseId.class);
        assertEquals(new ExerciseId("42", "lists"), oldFormat);
        assertEquals("\"[42]lists\"", JSON.writeValueAsString(oldFormat));
        assertEquals(new ExerciseId("42", null), JSON.readValue("42", ExerciseId.class));
        assertNull(JSON.readValue("null", ExerciseId.class));
        for (String invalid : new String[]{"\"broken-id\"", "42.5", "[]", "{}"}) {
            assertThrows(DatabindException.class, () -> JSON.readValue(invalid, ExerciseId.class));
        }
    }

    @Test
    void distinguishesOmittedFieldsFromExplicitNullsAndZeros() {
        assertNull(JSON.readValue("""
                {"version":null}
                """, SharingPluginConfig.class).version());
        assertEquals(List.of(), JSON.readValue("{}", SearchResultDTO.class).supportedActions());
        assertNull(JSON.readValue("""
                {"supportedActions":null}
                """, SearchResultDTO.class).supportedActions());

        var defaultQuery = JSON.readValue("{}", SearchInputDTO.class);
        assertEquals(10, defaultQuery.pageSize());
        assertEquals(SearchOrdering.getDefault(), defaultQuery.ordering());
        var explicitQuery = JSON.readValue("""
                {"ordering":null,"pageSize":0}
                """, SearchInputDTO.class);
        assertEquals(0, explicitQuery.pageSize());
        assertNull(explicitQuery.ordering());
    }

    @Test
    void preservesLegacyMetadataFilterNamesAndNormalization() {
        var metadata = JSON.readValue("""
                {"programmingLanguage":"","naturalLanguage":["de","",null],"format":"","parentId":"root"}
                """, SearchInputMetadataDTO.class);
        assertNull(metadata.programmingLanguage());
        assertEquals("", metadata.format());
        assertEquals("root", metadata.parentId());
        assertEquals(Arrays.asList("de", null, null), metadata.naturalLanguage());
        assertEquals("de, null, null", JSON.readTree(JSON.writeValueAsString(metadata)).get("naturalLanguagesAsString").asText());

        var provided = JSON.readValue("""
                {"title":"Lists","collectionContent":["private"],"publicVisibility":{"except":["members",null]}}
                """, UserProvidedMetadataDTO.class);
        assertNull(provided.collectionContent());
        assertFalse(JSON.readTree(JSON.writeValueAsString(provided)).has("collectionContent"));
        assertEquals(Arrays.asList("members", null), provided.publicVisibility().except());
    }

    @Test
    void protectsRecordComponentsFromMutatingTheUnderlyingValues() {
        var actions = new ArrayList<SharingPluginConfig.Action>();
        actions.add(null);
        var config = new SharingPluginConfig("Artemis", actions);
        actions.clear();

        assertEquals(Arrays.asList((SharingPluginConfig.Action) null), config.actions());
        assertThrows(UnsupportedOperationException.class, () -> config.actions().clear());

        var start = new Date(1000L);
        var validity = new UserProvidedMetadataDTO.Validity(start, null);
        start.setTime(2000L);
        validity.start().setTime(3000L);
        assertEquals(new Date(1000L), validity.start());
    }

    @Test
    void keepsTheLegacyTokenOnTheWireWithoutLoggingIt() {
        var request = JSON.readValue("""
                {"userPrincipal":{"name":"user","gitLabAccessToken":"example-token"}}
                """, SearchRequestDTO.class);
        assertEquals("example-token", request.userPrincipal().gitLabAccessToken());
        assertFalse(request.toString().contains("example-token"));
        assertEquals("example-token",
                JSON.readTree(JSON.writeValueAsString(request)).get("userPrincipal").get("gitLabAccessToken").asText());
    }

    private static void assertVisibility(ProjectVisibility visibility, String value) {
        assertEquals(visibility, JSON.readValue("\"" + value + "\"", ProjectVisibility.class));
        assertEquals("\"" + value + "\"", JSON.writeValueAsString(visibility));
    }

    private static String fixture(String name) throws IOException {
        try (var stream = WireCompatibilityTest.class.getResourceAsStream("/wire-1.2.1/" + name)) {
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static void assertJsonEquals(String expected, String actual) {
        assertEquals(JSON.readTree(expected), JSON.readTree(actual));
    }
}
