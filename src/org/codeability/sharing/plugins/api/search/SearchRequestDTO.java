package org.codeability.sharing.plugins.api.search;

import org.codeability.sharing.plugins.api.UserPrincipal;

/** 
 * this class is combining credentials and the search query.
 * @author Michael Breu
 *
 */
public class SearchRequestDTO {
	
	private UserPrincipal userPrincipal;
	private  SearchInputDTO query;
	
	
	public SearchRequestDTO(UserPrincipal userPrincipal, SearchInputDTO query) {
		super();
		this.userPrincipal = userPrincipal;
		this.query = query;
	}
	
	public SearchRequestDTO() {
		// JSON
	}
	/**
	 * @return the query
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

	/**
	 * @return the userPrincipal
	 */
	public UserPrincipal getUserPrincipal() {
		return userPrincipal;
	}

	/**
	 * @param userPrincipal the userPrincipal to set
	 */
	public void setUserPrincipal(UserPrincipal userPrincipal) {
		this.userPrincipal = userPrincipal;
	}
	
	
}
