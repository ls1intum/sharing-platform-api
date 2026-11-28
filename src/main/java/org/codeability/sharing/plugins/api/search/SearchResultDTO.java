// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.codeability.sharing.plugins.api.internal.Lists;

/** An exercise hit with its repository, metadata and applicable actions. */
@JsonInclude(JsonInclude.Include.ALWAYS)
public record SearchResultDTO(
        GitProjectDTO project,
        MetadataFile file,
        UserProvidedMetadataDTO metadata,
        SearchStatisticsDTO searchStatistics,
        String exerciseId,
        int ranking5,
        List<PluginActionInfo> supportedActions) {

    public SearchResultDTO {
        supportedActions = Lists.immutableCopy(supportedActions);
    }

    /**
     * Copies the exercise description, as in the original API.
     *
     * @param original source of the project, file and metadata
     */
    public SearchResultDTO(SearchResultDTO original) {
        this(original.project, original.file, original.metadata, null, null, 0, List.of());
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    private static SearchResultDTO fromJson(JsonInput input) {
        return new SearchResultDTO(input.project, input.file, input.metadata, input.searchStatistics, input.exerciseId,
                input.ranking5, input.supportedActions);
    }

    // Omission yields an empty list. Explicit null still represents a null list.
    private static final class JsonInput {
        public GitProjectDTO project;
        public MetadataFile file;
        public UserProvidedMetadataDTO metadata;
        public SearchStatisticsDTO searchStatistics;
        public String exerciseId;
        public int ranking5;
        public List<PluginActionInfo> supportedActions = List.of();
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof SearchResultDTO result
                && Objects.equals(project, result.project)
                && Objects.equals(file, result.file)
                && Objects.equals(metadata, result.metadata)
                && Objects.equals(searchStatistics, result.searchStatistics)
                && Objects.equals(exerciseId, result.exerciseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(exerciseId, file, metadata, project, searchStatistics);
    }

    /** An action the user can perform on a search result. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    public record PluginActionInfo(String plugin, String action, String commandName) {
    }

    /** Repository file associated with an indexed exercise. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    public record MetadataFile(
            String filename,
            String path,
            @JsonProperty("commit_id") String commitId,
            String parentId,
            List<String> children,
            @JsonIgnore Instant indexingDate,
            @JsonIgnore Instant lastActivityAt) {

        public MetadataFile {
            children = Lists.immutableCopy(children);
        }

        @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
        private static MetadataFile fromJson(
                @JsonProperty("filename") String filename,
                @JsonProperty("path") String path,
                @JsonProperty("commit_id") String commitId,
                @JsonProperty("parentId") String parentId,
                @JsonProperty("children") List<String> children,
                @JsonProperty("indexing_date") Object indexingDate,
                @JsonProperty("last_activity_at") Object lastActivityAt) {
            return new MetadataFile(filename, path, commitId, parentId, children,
                    WireTimestamp.parse(indexingDate), WireTimestamp.parse(lastActivityAt));
        }

        @JsonGetter("indexing_date")
        private String indexingDateOnWire() {
            return WireTimestamp.format(indexingDate);
        }

        @JsonGetter("last_activity_at")
        private String lastActivityOnWire() {
            return WireTimestamp.format(lastActivityAt);
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof MetadataFile file && Objects.equals(path, file.path) && Objects.equals(commitId, file.commitId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(path, commitId);
        }
    }
}
