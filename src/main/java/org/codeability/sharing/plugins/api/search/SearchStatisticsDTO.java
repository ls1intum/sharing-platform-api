// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;

/** Counters and badge status for a search result. */
@JsonInclude(JsonInclude.Include.ALWAYS)
public record SearchStatisticsDTO(Integer views, Integer downloads, Boolean badgeRewarded) implements Serializable {

    private static final long serialVersionUID = 1L;
}
