// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search;

import java.time.Instant;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.codeability.sharing.plugins.api.internal.Lists;

/** Repository metadata returned by the Sharing Platform. */
@JsonInclude(JsonInclude.Include.ALWAYS)
@JsonIgnoreProperties("projectId")
public record GitProjectDTO(
        @JsonProperty("project_id") int id,
        @JsonProperty("project_name") String projectName,
        String namespace,
        @JsonProperty("main_group") String mainGroup,
        @JsonProperty("sub_group") String subGroup,
        String url,
        @JsonIgnore Instant lastActivityAt,
        ProjectVisibility visibility,
        List<String> users,
        List<String> groups,
        @JsonProperty("star_count") int starCount,
        @JsonProperty("open_issues_count") int openIssuesCount,
        @JsonProperty("forks_count") int forksCount,
        String description,
        boolean archived,
        @JsonProperty("commit_id") String commitId) {

    public GitProjectDTO {
        users = Lists.immutableCopy(users);
        groups = Lists.immutableCopy(groups);
    }

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    private static GitProjectDTO fromJson(
            @JsonProperty("project_id") int id,
            @JsonProperty("project_name") String projectName,
            @JsonProperty("namespace") String namespace,
            @JsonProperty("main_group") String mainGroup,
            @JsonProperty("sub_group") String subGroup,
            @JsonProperty("url") String url,
            @JsonProperty("last_activity_at") Object lastActivityAt,
            @JsonProperty("visibility") ProjectVisibility visibility,
            @JsonProperty("users") List<String> users,
            @JsonProperty("groups") List<String> groups,
            @JsonProperty("star_count") int starCount,
            @JsonProperty("open_issues_count") int openIssuesCount,
            @JsonProperty("forks_count") int forksCount,
            @JsonProperty("description") String description,
            @JsonProperty("archived") boolean archived,
            @JsonProperty("commit_id") String commitId) {
        return new GitProjectDTO(id, projectName, namespace, mainGroup, subGroup, url, WireTimestamp.parse(lastActivityAt),
                visibility, users, groups, starCount, openIssuesCount, forksCount, description, archived, commitId);
    }

    @JsonGetter("last_activity_at")
    private String lastActivityOnWire() {
        return WireTimestamp.format(lastActivityAt);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof GitProjectDTO project && project.id == id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
