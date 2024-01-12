package org.codeability.sharing.plugins.api.search.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.text.ParseException;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ExerciseIdTests {

	@Test
	void testVariousStringRepresentations() throws ParseException {
		ExerciseId id1 = ExerciseId.fromString("123");
		Assertions.assertNull(id1.getGitUrl());
		Assertions.assertEquals("123", id1.getProjectId());
		Assertions.assertNull(id1.getPath());
		Assertions.assertEquals("[123]", id1.toString());

		ExerciseId id2 = ExerciseId.fromString("[124]");
		Assertions.assertNull(id2.getGitUrl());
		Assertions.assertEquals("124", id2.getProjectId());
		Assertions.assertNull(id2.getPath());
		Assertions.assertEquals("[124]", id2.toString());

		ExerciseId id3 = ExerciseId.fromString("[124]subDir/meta.yml");
		Assertions.assertNull(id3.getGitUrl());
		Assertions.assertEquals("124", id3.getProjectId());
		Assertions.assertEquals("subDir/meta.yml", id3.getPath());
		Assertions.assertEquals("[124]subDir/meta.yml", id3.toString());

		ExerciseId id4 = ExerciseId.fromString("[124]/subDir2/meta.yml");
		Assertions.assertNull(id4.getGitUrl());
		Assertions.assertEquals("124", id4.getProjectId());
		Assertions.assertEquals("subDir2/meta.yml", id4.getPath());
		Assertions.assertEquals("[124]subDir2/meta.yml", id4.toString());
		
		ExerciseId id5 = ExerciseId.fromString("https://sharing.codeability-austria.uibk.ac.at/sharing/health-check-tests/collection_tests/collectionstests1[126]/subDir2/meta.yml");
		Assertions.assertEquals("https://sharing.codeability-austria.uibk.ac.at/sharing/health-check-tests/collection_tests/collectionstests1", id5.getGitUrl());
		Assertions.assertEquals("126", id5.getProjectId());
		Assertions.assertEquals("subDir2/meta.yml", id5.getPath());

		ExerciseId id6 = ExerciseId.fromString("https://sharing.codeability-austria.uibk.ac.at/sharing/health-check-tests/collection_tests/collectionstests1[]/subDir2/meta.yml");
		Assertions.assertEquals("https://sharing.codeability-austria.uibk.ac.at/sharing/health-check-tests/collection_tests/collectionstests1", id6.getGitUrl());
		Assertions.assertNull(id6.getProjectId());
		Assertions.assertEquals("subDir2/meta.yml", id6.getPath());
		Assertions.assertEquals("https://sharing.codeability-austria.uibk.ac.at/sharing/health-check-tests/collection_tests/collectionstests1[]subDir2/meta.yml", id6.toString());
	}

	@Test
	void testGetRoot() throws ParseException {
		ExerciseId id1 = ExerciseId.fromString("123");
		Assertions.assertEquals(id1, id1.getRootExerciseId());

		ExerciseId id2 = ExerciseId.fromString("[124]");
		Assertions.assertEquals(id2, id2.getRootExerciseId());

		ExerciseId id3 = ExerciseId.fromString("[124]subDir/meta.yml");
		Assertions.assertEquals(id2, id3.getRootExerciseId());

		ExerciseId id4 = ExerciseId.fromString("[124]/subDir2/meta.yml");
		Assertions.assertEquals(id2, id4.getRootExerciseId());

		ExerciseId id5 = ExerciseId.fromString(
				"https://sharing.codeability-austria.uibk.ac.at/sharing/health-check-tests/collection_tests/collectionstests1[126]/subDir2/meta.yml");
		Assertions.assertEquals(new ExerciseId("126", null,
				"https://sharing.codeability-austria.uibk.ac.at/sharing/health-check-tests/collection_tests/collectionstests1"),
				id5.getRootExerciseId());

		ExerciseId id6 = ExerciseId.fromString(
				"https://sharing.codeability-austria.uibk.ac.at/sharing/health-check-tests/collection_tests/collectionstests1[]/subDir2/meta.yml");
		Assertions.assertEquals(new ExerciseId(null, null,
				"https://sharing.codeability-austria.uibk.ac.at/sharing/health-check-tests/collection_tests/collectionstests1"),
				id6.getRootExerciseId());
	}

    @ParameterizedTest
    @ValueSource(strings = { "[3]", "[3]path", "[3]path1/path2" })
    public void parseVariousIds(String externalRepresentation) throws ParseException {
    	Assertions.assertEquals(externalRepresentation, ExerciseId.fromString(externalRepresentation).toString());
    }

    @Test
	void parseIdsWithTrailingSlashes() throws ParseException {
        Assertions.assertEquals("[30]abc", ExerciseId.fromString("30:/abc").toString());
        Assertions.assertEquals("[30]abc", ExerciseId.fromString("30://abc").toString());
        Assertions.assertEquals("[30]", ExerciseId.fromString("30://").toString());
        Assertions.assertEquals("[30]abc/def", ExerciseId.fromString("30:/abc/def").toString());
    }

    @ParameterizedTest
    @ValueSource(strings = { "=", ":path", "3x2", "3x2:/asd", "asdf=asd:30", "cyc:[123]abd", "[123", "123]", "[aaa]"})
    public void parseCorruptIds(String corruptIds) throws ParseException {
        Assertions.assertThrows(ParseException.class, () -> ExerciseId.fromString(corruptIds));
    }

	@ParameterizedTest
	@ValueSource(strings = {"[123]", "[23]a/b"})
	void testJSONRepresentationSerialize(String exerciseIdString)
			throws ParseException, JsonProcessingException {

		ExerciseId id = ExerciseId.fromString(exerciseIdString);
		ObjectMapper mapper = new ObjectMapper();
		String jsonString = mapper.writerWithDefaultPrettyPrinter()
				.writeValueAsString(id);
		Assertions.assertEquals('"' + exerciseIdString + '"', jsonString);
	}
	@ParameterizedTest
	@ValueSource(strings = {"[123]", "[23]a/b"})
	void testJSONRepresentationDeserialize(String exerciseIdString)
			throws ParseException, JsonProcessingException {

		ObjectMapper mapper = new ObjectMapper();
		ExerciseId readId = mapper.readerFor(ExerciseId.class)
				.readValue('"' + exerciseIdString + '"');
		Assertions.assertEquals(exerciseIdString, readId.toString());
	}

}
