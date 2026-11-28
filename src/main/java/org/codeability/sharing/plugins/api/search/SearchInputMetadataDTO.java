// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Metadata filters for a search.
 *
 * @author Michael Breu
 */
public record SearchInputMetadataDTO(
        String programmingLanguage,
        String keyword,
        List<String> naturalLanguage,
        String license,
        String author,
        String learningResourceType,
        String format,
        String parentId) {

    public SearchInputMetadataDTO {
        programmingLanguage = emptyToNull(programmingLanguage);
        keyword = emptyToNull(keyword);
        license = emptyToNull(license);
        author = emptyToNull(author);
        if (naturalLanguage != null) {
            naturalLanguage = naturalLanguage.stream().map(SearchInputMetadataDTO::emptyToNull).toList();
        }
    }

    public SearchInputMetadataDTO(String programmingLanguage, String keyword, List<String> naturalLanguage,
            String license, String author, String format) {
        this(programmingLanguage, keyword, naturalLanguage, license, author, null, emptyToNull(format), null);
    }

    public boolean hasMetadataInput() {
        return programmingLanguage != null || keyword != null || author != null || license != null;
    }

    @JsonProperty(value = "naturalLanguagesAsString", access = JsonProperty.Access.READ_ONLY)
    public String getNaturalLanguagesAsString() {
        return naturalLanguage == null ? "null" : String.join(", ", naturalLanguage);
    }

    private static String emptyToNull(String value) {
        return "".equals(value) ? null : value;
    }
}
