package org.codeability.sharing.plugins.api.search;

import java.util.List;

import org.codeability.sharing.plugins.api.search.UserProvidedMetadataDTO.ExerciseType;

public class SearchInputMetadataDTO {
    private String programmingLanguage;
    private String keyword;
    private List<String> naturalLanguage;
    private String license;
    private String author;
    private List<UserProvidedMetadataDTO.ExerciseType> types;

    public SearchInputMetadataDTO() {
    }

    public SearchInputMetadataDTO(String programmingLanguage,
                                  String keyword,
                                  List<String> naturalLanguage,
                                  String license,
                                  String author) {
        this.programmingLanguage = mapEmptyString(programmingLanguage);
        this.keyword = mapEmptyString(keyword);
        this.naturalLanguage = naturalLanguage;
        this.license = mapEmptyString(license);
        this.author = mapEmptyString(author);
    }

    private static String mapEmptyString(String str) {
        return "".equals(str) ? null : str;
    }

    public boolean hasMetadataInput() {
        return !(programmingLanguage == null
            && keyword == null
            && author == null
            && license == null);
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = mapEmptyString(programmingLanguage);
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = mapEmptyString(keyword);
    }

    public List<String> getNaturalLanguage() {
        return naturalLanguage;
    }

    public void setNaturalLanguage(List<String> naturalLanguage) {
        this.naturalLanguage = naturalLanguage;
    }

    public String getLicense() {
        return license;
    }

    public void setLicense(String license) {
        this.license = mapEmptyString(license);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = mapEmptyString(author);
    }

    /**
	 * @return the types
	 */
	public List<ExerciseType> getTypes() {
		return types;
	}

	/**
	 * @param types the types to set
	 */
	public void setTypes(List<ExerciseType> types) {
		this.types = types;
	}

	@Override
    public String toString() {
        return "programmingLanguage: " + this.programmingLanguage
            + ", keyword: " + this.keyword
            + ", naturalLanguage: " + this.naturalLanguage.toString()
            + ", license: " + this.license
            + ", author: " + this.author;
    }
}
