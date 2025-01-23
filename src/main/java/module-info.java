/**
 * module for sharing platform api
 * @author Michael Breu
 *
 */
module sharingPluginPlatform {
	exports org.codeability.sharing.plugins.api;
	exports org.codeability.sharing.plugins.api.search;
	opens org.codeability.sharing.plugins.api.search.util;
	
	requires com.fasterxml.jackson.annotation;
	requires org.apache.commons.lang3;
	requires transitive gitlab4j.api;
	requires com.fasterxml.jackson.core;
	requires com.fasterxml.jackson.databind;
	requires gitlab4j.models;

}