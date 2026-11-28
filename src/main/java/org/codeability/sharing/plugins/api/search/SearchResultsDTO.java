// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonValue;
import org.codeability.sharing.plugins.api.internal.Lists;

/**
 * A page of search results.
 *
 * @param searchResult hits on the requested page
 * @param hitCount total hits for the query
 * @param pageStartIndex index of the first hit on the page
 */
public record SearchResultsDTO(List<SearchResultDTO> searchResult, long hitCount, long pageStartIndex) {

    public SearchResultsDTO {
        searchResult = Lists.immutableCopy(searchResult);
    }

    public enum GitProjectVisibility {
        PRIVATE("private"), PUBLIC("public"), INTERNAL("internal");

        private final String externalName;

        GitProjectVisibility(String externalName) {
            this.externalName = externalName;
        }

        @JsonValue
        public String getExternalName() {
            return externalName;
        }
    }
}
