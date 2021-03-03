package org.codeability.sharing.plugins.api;

public class SharingPluginConfig {
	
	public static class Action {
		private String actionName;
		
	    private String importServiceURL;
	    
	    public Action(String actionName, String importServiceURL) {
			super();
			this.actionName = actionName;
			this.importServiceURL = importServiceURL;
		}

	    public Action() {
	    	// JSON
	    }

		/**
		 * @return the actionName
		 */
		public String getActionName() {
			return actionName;
		}

		/**
		 * @param actionName the actionName to set
		 */
		public void setActionName(String actionName) {
			this.actionName = actionName;
		}

		public String getImportServiceURL() {
	        return importServiceURL;
	    }

	    public void setImportServiceURL(String importServiceURL) {
	        this.importServiceURL = importServiceURL;
	    }
		
	}
	
	private String pluginName;
	
	public SharingPluginConfig(String pluginName, Action[] actions) {
		super();
		this.pluginName = pluginName;
		this.actions = actions;
	}

	private Action[] actions;

    public SharingPluginConfig() {
    	// JSON
    }

	public String getPluginName() {
		return pluginName;
	}

	public void setPluginName(String pluginName) {
		this.pluginName = pluginName;
	}

	/**
	 * @return the actions
	 */
	public Action[] getActions() {
		return actions;
	}

	/**
	 * @param actions the actions to set
	 */
	public void setActions(Action[] actions) {
		this.actions = actions;
	}




}
