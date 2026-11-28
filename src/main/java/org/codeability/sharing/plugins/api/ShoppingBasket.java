// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api;

import java.util.List;

import org.codeability.sharing.plugins.api.internal.Lists;
import org.codeability.sharing.plugins.api.search.SearchResultDTO;

/**
 * Exercises selected for transfer by a user.
 *
 * @param userInfo information about the user checking out the basket
 * @param exerciseInfo selected exercises, in basket position order
 * @param tokenValidUntil token expiry in milliseconds since the Unix epoch
 * @author Michael Breu
 */
public record ShoppingBasket(UserInfo userInfo, List<SearchResultDTO> exerciseInfo, long tokenValidUntil) {

    public ShoppingBasket {
        exerciseInfo = Lists.immutableCopy(exerciseInfo);
    }

    /**
     * Creates a basket with the legacy one-hour token lifetime.
     *
     * @deprecated supply the platform-issued expiry explicitly
     */
    @Deprecated
    public ShoppingBasket(UserInfo userInfo, List<SearchResultDTO> exerciseInfo) {
        this(userInfo, exerciseInfo, System.currentTimeMillis() + 60 * 60 * 1000L);
    }

    /**
     * User who checked out the basket.
     *
     * @param email identifier supplied by the platform
     * @author Michael Breu
     */
    public record UserInfo(String email) {
    }
}
