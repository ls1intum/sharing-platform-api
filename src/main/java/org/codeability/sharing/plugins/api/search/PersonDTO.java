// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search;

import java.io.Serializable;

/** A person associated with an exercise. */
public record PersonDTO(String name, String affiliation, String email) implements Serializable {

    private static final long serialVersionUID = 3651543384681399879L;
}
