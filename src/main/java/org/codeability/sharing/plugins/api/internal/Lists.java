package org.codeability.sharing.plugins.api.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Copies nullable JSON arrays without rejecting null elements. */
public final class Lists {

    private Lists() {
    }

    public static <T> List<T> immutableCopy(List<? extends T> values) {
        return values == null ? null : Collections.unmodifiableList(new ArrayList<>(values));
    }
}
