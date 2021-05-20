package org.codeability.sharing.plugins.api.search;

import java.util.List;

/**
 * DTO for search queries
 */

public class SearchInputDTO {
    private String fulltextQuery;
    private SearchInputMetadataDTO metadata;
    private List<String> selectedRepository;
    private List<String> selectedUniversity;
    private List<String> selectedFileFormat;

    private int page;
    /**
     * the default page size
     */
	public static final int PAGE_SIZE = 10;

    /**
     * empty constructor for JSON.
     */
    public SearchInputDTO() {
    	// empty for JSON
    }
    
    /**
     * convenience constructor for search input
     * @param fulltextQuery the full text query
     * @param metadata the meta data
     * @param selectedRepository the selected repository
     * @param selectedUniversity the selected university
     * @param selectedFileFormat the selected file format
     * @param page the page
     */
    public SearchInputDTO(String fulltextQuery, SearchInputMetadataDTO metadata,
                          List<String> selectedRepository, List<String> selectedUniversity,
                          List<String> selectedFileFormat, int page) {
        this.fulltextQuery = fulltextQuery;
        this.metadata = metadata;
        this.selectedRepository = selectedRepository;
        this.selectedUniversity = selectedUniversity;
        this.selectedFileFormat = selectedFileFormat;
        this.page = page;
    }

    /**
     * returns the full text query
     * @return
     */
    public String getFulltextQuery() {
        return fulltextQuery;
    }

    /**
     * sets the full text query
     * @param fulltextQuery
     */
    public void setFulltextQuery(String fulltextQuery) {
        this.fulltextQuery = fulltextQuery;
    }

    /**
     * returns the meta data
     * @return
     */
    public SearchInputMetadataDTO getMetadata() {
        return metadata;
    }

    /**
	 * @param metadata the metadata to set
	 */
	public void setMetadata(SearchInputMetadataDTO metadata) {
		this.metadata = metadata;
	}
	
	/**
	 * returns the selected repository.
	 * @return
	 */
	public List<String> getSelectedRepository() {
        return selectedRepository;
    }

    public void setSelectedRepository(List<String> selectedRepository) {
        this.selectedRepository = selectedRepository;
    }

    public List<String> getSelectedUniversity() {
        return selectedUniversity;
    }

    public void setSelectedUniversity(List<String> selectedUniversity) {
        this.selectedUniversity = selectedUniversity;
    }

    public List<String> getSelectedFileFormat() {
        return selectedFileFormat;
    }

    public void setSelectedFileFormat(List<String> selectedFileFormat) {
        this.selectedFileFormat = selectedFileFormat;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public boolean hasMetadataInput() {
        return this.metadata.hasMetadataInput();
    }

    @Override
	public String toString() {
		return "SearchInputDTO [fulltextQuery=" + fulltextQuery + ", selectedRepository=" + selectedRepository + ", selectedUniversity="
				+ selectedUniversity + ", selectedFileFormat=" + selectedFileFormat + ", page=" + page + ", metadata: {" + metadata + "}]";
	}


}
