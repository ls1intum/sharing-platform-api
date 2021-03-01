package org.codeability.sharing.plugins.api;

public class SharingPluginConfig {

    public SharingPluginConfig() {
        // for JSON
    }

    public String getImportServiceURL() {
        return importServiceURL;
    }

    public void setImportServiceURL(String importServiceURL) {
        this.importServiceURL = importServiceURL;
    }

    private String importServiceURL;


}
