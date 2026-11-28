// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api;

/**
 * User information and access token supplied with a legacy search request.
 *
 * @param name informative user name
 * @param gitLabAccessToken OAuth 2 access token used by the platform to load permissions
 * @author Michael Breu
 */
public record UserPrincipal(String name, String gitLabAccessToken) {

    @Override
    public String toString() {
        return "UserPrincipal[name=" + name + "]";
    }
}
