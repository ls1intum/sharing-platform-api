package org.codeability.sharing.plugins.api.search;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import org.codeability.sharing.plugins.api.jsonSupport.NoUTCInstantDeserializer;
import org.codeability.sharing.plugins.api.jsonSupport.UTCInstantSerializer;
import org.gitlab4j.api.models.Visibility;

import java.time.Instant;
import java.util.List;


@JsonInclude(JsonInclude.Include.ALWAYS)
public class GitProjectDTO {
    private int project_id;
    private String project_name;
    private String namespace;
    private String main_group;
    private String sub_group;
    private String url;

    private String notPresent;
    @JsonDeserialize(converter = NoUTCInstantDeserializer.class)
    @JsonSerialize(converter = UTCInstantSerializer.class)
    private Instant last_activity_at;
    private Visibility visibility;
    private List<String> users;
    private List<String> groups;
    private int star_count;
    private int open_issues_count;
    private int forks_count;
    private String description;
    private boolean archived;
    private String commit_id;

    public String getNotPresent() {
        return notPresent;
    }

    public void setNotPresent(String notPresent) {
        this.notPresent = notPresent;
    }

    public int getProject_id() {
        return project_id;
    }

    public void setProject_id(int project_id) {
        this.project_id = project_id;
    }

    public Instant getLast_activity_at() {
        return last_activity_at;
    }

    public void setLast_activity_at(Instant last_activity_at) {
        this.last_activity_at = last_activity_at;
    }

    public String getProject_name() {
        return project_name;
    }

    public void setProject_name(String project_name) {
        this.project_name = project_name;
    }

    public String getNamespace() {
        return namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    public String getMain_group() {
        return main_group;
    }

    public void setMain_group(String main_group) {
        this.main_group = main_group;
    }

    public String getSub_group() {
        return sub_group;
    }

    public void setSub_group(String sub_group) {
        this.sub_group = sub_group;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @SuppressWarnings({"unused", "PMD.AvoidDuplicateLiterals"})
    public Visibility getVisibility() {
        return visibility;
    }

    public void setVisibility(Visibility visibility) {
        this.visibility = visibility;
    }

    @SuppressWarnings("unused")
    public List<String> getUsers() {
        return users;
    }

    public void setUsers(List<String> users) {
        this.users = users;
    }

    @SuppressWarnings("unused")
    public List<String> getGroups() {
        return groups;
    }

    public void setGroups(List<String> groups) {
        this.groups = groups;
    }

    @SuppressWarnings("unused")
    public int getStar_count() {
        return star_count;
    }

    @SuppressWarnings("unused")
    public void setStar_count(int star_count) {
        this.star_count = star_count;
    }

    @SuppressWarnings("unused")
    public int getOpen_issues_count() {
        return open_issues_count;
    }

    public void setOpen_issues_count(int open_issues_count) {
        this.open_issues_count = open_issues_count;
    }

    @SuppressWarnings("unused")
    public int getForks_count() {
        return forks_count;
    }

    public void setForks_count(int forks_count) {
        this.forks_count = forks_count;
    }

    @SuppressWarnings("unused")
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @SuppressWarnings("unused")
    public boolean isArchived() {
        return archived;
    }

    public void setArchived(boolean archived) {
        this.archived = archived;
    }

    @SuppressWarnings("unused")
    public String getCommit_id() {
        return commit_id;
    }

    public void setCommit_id(String commit_id) {
        this.commit_id = commit_id;
    }

    /**
     * returns the project_id
     *
     * @return the project_id
     * @deprecated use getProject_id
     */
    @JsonIgnore
    @Deprecated
    public int getProjectId() {
        return project_id;
    }

    /**
     * sets the project_id
     *
     * @param project_id the project id
     * @deprecated use setProject_id
     */
    @Deprecated
    public void setProjectId(int project_id) {
        this.project_id = project_id;
    }

    @Override
    public final int hashCode() {
        return Integer.hashCode(project_id);
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GitProjectDTO)) {
            return false;
        }
        GitProjectDTO other = (GitProjectDTO) obj;
        return this.project_id == other.project_id;
    }

    @Override
    public String toString() {
        return "Project: { project_id: " + project_id
                + ", project_name: " + project_name
                + ", namespace: " + namespace
                + ", main_group: " + main_group
                + ", sub_group: " + sub_group
                + ", url: " + url
                + " }";
    }
}
