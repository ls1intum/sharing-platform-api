package org.codeability.sharing.plugins.api.search;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;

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
        SearchResultDTO exercise = basket.exerciseInfo[0];

        assertEquals(1760000000000L, basket.tokenValidUntil);
        assertEquals("[42]lists", exercise.getExerciseId());
        assertEquals("Wörter und Listen", exercise.getMetadata().getTitle());
        assertEquals("https://git.example.org/exercises/lists", exercise.getMetadata().getRepositoryURL());

        assertEquals(ProjectVisibility.INTERNAL, exercise.getProject().getVisibility());
        assertEquals(Instant.parse("2025-10-02T11:22:33.123Z"), exercise.getProject().getLast_activity_at());
        assertEquals(Instant.parse("2025-10-02T11:23:33Z"), exercise.getFile().getIndexing_date());
        assertNull(exercise.getFile().getLast_activity_at());
        assertJsonEquals(fixture, JSON.writeValueAsString(basket));
    }

    @Test
    void pluginAndSearchRequestMatchPublished121() throws IOException {
        String plugin = fixture("plugin.json");
        String searchRequest = fixture("search-request.json");

        assertJsonEquals(plugin, JSON.writeValueAsString(JSON.readValue(plugin, SharingPluginConfig.class)));
        assertJsonEquals(searchRequest, JSON.writeValueAsString(JSON.readValue(searchRequest, SearchRequestDTO.class)));
        assertEquals("0.1", JSON.readValue("{}", SharingPluginConfig.class).version);
        assertEquals(0L, JSON.readValue("{}", ShoppingBasket.class).tokenValidUntil);
    }

    @Test
    void visibilityMatchesPublished121() {
        assertVisibility(ProjectVisibility.PRIVATE, "private");
        assertVisibility(ProjectVisibility.PUBLIC, "public");
        assertVisibility(ProjectVisibility.INTERNAL, "internal");
        for (String value : new String[]{"\"PUBLIC\"", "\"future\"", "1", "null"}) {
            assertNull(JSON.readValue("{\"visibility\":" + value + "}", GitProjectDTO.class).getVisibility());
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
        assertEquals(Instant.parse("2025-10-02T11:22:33.123Z"), exercise.getProject().getLast_activity_at());
        assertEquals(Instant.parse("2025-10-02T11:22:33.000000123Z"), exercise.getFile().getIndexing_date());
        assertNull(exercise.getFile().getLast_activity_at());
        var blankTimestamp = JSON.readValue("{\"last_activity_at\":\"\"}", GitProjectDTO.class);
        assertNull(blankTimestamp.getLast_activity_at());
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
