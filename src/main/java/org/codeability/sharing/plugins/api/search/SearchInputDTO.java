// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;

/** Search terms, filters, ordering weights and pagination. */
public record SearchInputDTO(
        String fulltextQuery,
        SearchInputMetadataDTO metadata,
        List<String> selectedRepository,
        List<String> selectedUniversity,
        List<String> selectedFileFormat,
        SearchOrdering ordering,
        int page,
        int pageSize) {

    private static final int DEFAULT_PAGE_SIZE = 10;

    public SearchInputDTO {
        selectedRepository = selectedRepository == null ? null : selectedRepository.stream().toList();
        selectedUniversity = selectedUniversity == null ? null : selectedUniversity.stream().toList();
        selectedFileFormat = selectedFileFormat == null ? null : selectedFileFormat.stream().toList();
    }

    public SearchInputDTO(String fulltextQuery, SearchInputMetadataDTO metadata, List<String> selectedRepository,
            List<String> selectedUniversity, List<String> selectedFileFormat, int page) {
        this(fulltextQuery, metadata, selectedRepository, selectedUniversity, selectedFileFormat,
                SearchOrdering.getDefault(), page, DEFAULT_PAGE_SIZE);
    }

    public boolean hasMetadataInput() {
        return metadata.hasMetadataInput();
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    private SearchInputDTO(JsonInput input) {
        this(input.fulltextQuery, input.metadata, input.selectedRepository, input.selectedUniversity,
                input.selectedFileFormat, input.ordering, input.page, input.pageSize);
    }

    // The field initializers preserve the defaults independently of an explicit null or zero.
    private static final class JsonInput {
        public String fulltextQuery;
        public SearchInputMetadataDTO metadata;
        public List<String> selectedRepository;
        public List<String> selectedUniversity;
        public List<String> selectedFileFormat;
        public SearchOrdering ordering = SearchOrdering.getDefault();
        public int page;
        public int pageSize = DEFAULT_PAGE_SIZE;
    }
}
