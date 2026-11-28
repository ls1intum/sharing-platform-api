// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SearchResultDTOTest {

    @Test
    void emptyCopyPreservesEquality() {
        var original = new SearchResultDTO();
        var copy = new SearchResultDTO(original);

        assertEquals(original, copy);
        assertEquals(original.hashCode(), copy.hashCode());
    }
}
