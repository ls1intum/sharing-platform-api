// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class SearchResultDTOTest {

    @Test
    void emptyCopyPreservesEquality() {
        var original = new SearchResultDTO(null, null, null, null, null, 0, List.of());
        var copy = new SearchResultDTO(original);

        assertEquals(original, copy);
        assertEquals(original.hashCode(), copy.hashCode());
    }
}
