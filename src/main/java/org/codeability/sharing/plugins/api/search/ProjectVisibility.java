package org.codeability.sharing.plugins.api.search;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/** Visibility of a project returned by the Sharing Platform. */
public enum ProjectVisibility {
    /** Accessible publicly. */
    PUBLIC("public"),
    /** Access is restricted to authorized users. */
    PRIVATE("private"),
    /** Access is restricted to the platform's internal users. */
    INTERNAL("internal");

    private final String wireValue;

    ProjectVisibility(String wireValue) {
        this.wireValue = wireValue;
    }

    /**
     * Resolves a case-sensitive platform value. Unrecognized values are treated as missing.
     *
     * @param value the platform value
     * @return the matching visibility or {@code null}
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ProjectVisibility fromWireValue(String value) {
        for (ProjectVisibility visibility : values()) {
            if (visibility.wireValue.equals(value)) {
                return visibility;
            }
        }
        return null;
    }

    /**
     * @return the value sent on the wire
     */
    @JsonValue
    public String toWireValue() {
        return wireValue;
    }

    @Override
    public String toString() {
        return wireValue;
    }
}
