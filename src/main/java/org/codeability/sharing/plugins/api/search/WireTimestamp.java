package org.codeability.sharing.plugins.api.search;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

/** Converts the Sharing Platform's JSON timestamp forms at the DTO boundary. */
final class WireTimestamp {

    private WireTimestamp() {
    }

    static String format(Instant value) {
        return value == null ? null : value.toString();
    }

    static Instant parse(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof String text) {
            String timestamp = text.trim();
            if (timestamp.isEmpty()) {
                return null;
            }
            if (timestamp.endsWith("Z")) {
                timestamp = timestamp.substring(0, timestamp.length() - 1);
            }
            return LocalDateTime.parse(timestamp).toInstant(ZoneOffset.UTC);
        }
        if (value instanceof List<?> parts) {
            if (parts.isEmpty()) {
                return null;
            }
            if (parts.size() >= 5 && parts.size() <= 7) {
                int second = parts.size() >= 6 ? component(parts, 5) : 0;
                int nano = parts.size() == 7 ? component(parts, 6) : 0;
                return LocalDateTime.of(component(parts, 0), component(parts, 1), component(parts, 2),
                        component(parts, 3), component(parts, 4), second, nano).toInstant(ZoneOffset.UTC);
            }
        }
        throw new IllegalArgumentException("Expected an ISO-8601 timestamp or a date-time array");
    }

    private static int component(List<?> parts, int index) {
        if (parts.get(index) instanceof Integer number) {
            return number;
        }
        throw new IllegalArgumentException("Expected an integer date-time component");
    }
}
