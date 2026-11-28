// Modified for the Sharing Platform API fork.
/**
 * Sharing Platform API contract.
 *
 * @author Michael Breu
 */
module sharingPluginPlatform {
    exports org.codeability.sharing.plugins.api;
    exports org.codeability.sharing.plugins.api.search;
    exports org.codeability.sharing.plugins.api.search.util;
    exports org.codeability.sharing.plugins.api.util;

    opens org.codeability.sharing.plugins.api;
    opens org.codeability.sharing.plugins.api.search;

    requires com.fasterxml.jackson.annotation;
}
