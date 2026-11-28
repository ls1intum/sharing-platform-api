// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search;

import org.codeability.sharing.plugins.api.UserPrincipal;

/**
 * A search query and the principal on whose behalf the platform runs it.
 *
 * @author Michael Breu
 */
public record SearchRequestDTO(UserPrincipal userPrincipal, SearchInputDTO query) {
}
