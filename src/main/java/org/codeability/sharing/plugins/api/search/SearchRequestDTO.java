package org.codeability.sharing.plugins.api.search;

/** 
 * this class is combining credentials and the search query.
 * @author Michael Breu
 *
 */
public class SearchRequestDTO {
	private  SearchInputDTO query;
	
	
	/**
	 * comfort constructor with selected initialization values
	 * @param userPrincipal the user principal
	 * @param query the query
	 */
	public SearchRequestDTO(SearchInputDTO query) {
		super();
		this.query = query;
	}
	
	/**
	 * trivial constructor for JSON
	 */
	public SearchRequestDTO() {
		// JSON
	}
	/**
	 * @return the search query
	 */
	public SearchInputDTO getQuery() {
		return query;
	}
	/**
	 * @param query the query to set
	 */
	public void setQuery(SearchInputDTO query) {
		this.query = query;
	}	
}
