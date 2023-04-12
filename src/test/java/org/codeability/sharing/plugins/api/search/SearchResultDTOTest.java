package org.codeability.sharing.plugins.api.search;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import nl.jqno.equalsverifier.EqualsVerifier;
import nl.jqno.equalsverifier.Warning;

public class SearchResultDTOTest {

	@Test()
	@Disabled // was not able to make is running stable:
	// Unable to make field private java.lang.Integer
	// org.codeability.sharing.plugins.api.search.StatisticsDTO.views
	// accessible: module sharingPluginPlatform does not "opens
	// org.codeability.sharing.plugins.api.search" to unnamed module @6bca7e0d
    public void dtoEqualsVerifier() throws Exception {
        SearchResultDTO testSR = new SearchResultDTO();
        SearchResultDTO testSRclone = new SearchResultDTO(testSR);
		Assertions.assertEquals(testSR, testSRclone);
		
        EqualsVerifier
				.forClass(SearchStatisticsDTO.class)
				.usingGetClass()
				.suppress(Warning.NONFINAL_FIELDS)
				.verify();

        EqualsVerifier
            .forClass(SearchResultDTO.class)
				// .usingGetClass()
            .suppress(Warning.NONFINAL_FIELDS)
            .withIgnoredFields("ranking5", "supportedActions")
            .verify();
    }
}
