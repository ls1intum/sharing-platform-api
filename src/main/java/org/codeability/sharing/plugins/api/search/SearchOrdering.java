// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search;

/** Relative weights used to rank search results. */
public record SearchOrdering(double factorBadge, double factorDownloads, double factorViews) {

    public static SearchOrdering getDefault() {
        return new SearchOrdering(100, 10, 1);
    }
}
