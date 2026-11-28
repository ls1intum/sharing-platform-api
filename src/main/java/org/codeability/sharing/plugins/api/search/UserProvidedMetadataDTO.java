// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonEnumDefaultValue;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonValue;

/** User-provided exercise metadata returned by the platform. */
@JsonInclude(JsonInclude.Include.ALWAYS)
public record UserProvidedMetadataDTO(
        List<String> assesses,
        String audience,
        List<PersonDTO> contributor,
        List<PersonDTO> creator,
        String description,
        String difficulty,
        String educationalAlignment,
        String educationalFramework,
        List<String> educationalLevel,
        List<String> educationalUse,
        List<String> format,
        String identifier,
        String interactivityType,
        List<String> isBasedOn,
        String image,
        List<String> keyword,
        List<String> language,
        String learningResourceType,
        String license,
        String metadataVersion,
        List<String> programmingLanguage,
        List<PersonDTO> publisher,
        List<String> requires,
        String status,
        String structure,
        List<String> subject,
        List<String> teaches,
        String timeRequired,
        String title,
        String typicalAgeRange,
        String version,
        Validity valid,
        @JsonIgnore List<String> collectionContent,
        PublicVisibility publicVisibility,
        String repositoryURL) {

    public UserProvidedMetadataDTO {
        assesses = assesses == null ? null : assesses.stream().toList();
        contributor = contributor == null ? null : contributor.stream().toList();
        creator = creator == null ? null : creator.stream().toList();
        educationalLevel = educationalLevel == null ? null : educationalLevel.stream().toList();
        educationalUse = educationalUse == null ? null : educationalUse.stream().toList();
        format = format == null ? null : format.stream().toList();
        isBasedOn = isBasedOn == null ? null : isBasedOn.stream().toList();
        keyword = keyword == null ? null : keyword.stream().toList();
        language = language == null ? null : language.stream().toList();
        programmingLanguage = programmingLanguage == null ? null : programmingLanguage.stream().toList();
        publisher = publisher == null ? null : publisher.stream().toList();
        requires = requires == null ? null : requires.stream().toList();
        subject = subject == null ? null : subject.stream().toList();
        teaches = teaches == null ? null : teaches.stream().toList();
        collectionContent = collectionContent == null ? null : collectionContent.stream().toList();
    }

    /**
     * Copies the descriptive metadata using the original copy constructor's field selection.
     *
     * @param original source metadata
     */
    public UserProvidedMetadataDTO(UserProvidedMetadataDTO original) {
        this(original.assesses, original.audience, original.contributor, original.creator,
                original.description, original.difficulty, original.educationalAlignment, original.educationalFramework,
                original.educationalLevel, original.educationalUse, original.format, original.identifier,
                original.interactivityType, original.isBasedOn, original.image, original.keyword, original.language,
                original.learningResourceType, original.license, original.metadataVersion, original.programmingLanguage,
                original.publisher, original.requires, original.status, original.structure, original.subject, original.teaches,
                original.timeRequired, original.title, original.typicalAgeRange, original.version, null,
                original.collectionContent, null, original.repositoryURL);
    }

    /** Date range for which the metadata is valid. */
    public record Validity(Date start, Date end) {

        public Validity {
            start = copy(start);
            end = copy(end);
        }

        @Override
        public Date start() {
            return copy(start);
        }

        @Override
        public Date end() {
            return copy(end);
        }

        private static Date copy(Date date) {
            return date == null ? null : new Date(date.getTime());
        }
    }

    /** Restrictions on the public visibility of exercise metadata. */
    public record PublicVisibility(List<String> except) {

        public PublicVisibility {
            except = except == null ? null : except.stream().toList();
        }
    }

    /**
     * Legacy vocabulary for the free-text interactivity type.
     *
     * @deprecated the wire field accepts free text
     * @author Micha
     */
    @Deprecated
    public enum InteractivityTypeXXX {
        ACTIVE("active"),
        EXPOSITIVE("expositive"),
        MIXED("mixed"),
        @JsonEnumDefaultValue UNSPECIFIED("unspecified");

        private final String externalName;

        InteractivityTypeXXX(String externalName) {
            this.externalName = externalName;
        }

        @JsonValue
        public String getExternalName() {
            return externalName;
        }
    }
}
