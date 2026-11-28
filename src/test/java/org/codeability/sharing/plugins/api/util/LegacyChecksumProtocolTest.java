package org.codeability.sharing.plugins.api.util;

import static java.nio.charset.StandardCharsets.US_ASCII;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

import org.junit.jupiter.api.Test;

class LegacyChecksumProtocolTest {

    @Test
    void sortsByNameForDigestAndUsesIterationOrderForQuery() {
        var parameters = new LinkedHashMap<String, String>();
        parameters.put("z space", "a+b/🐍");
        parameters.put("a", "Grüße & +");
        var reversed = new LinkedHashMap<String, String>();
        reversed.put("a", parameters.get("a"));
        reversed.put("z space", parameters.get("z space"));

        String secret = "sëcret";
        Charset charset = Charset.defaultCharset();
        String expectedCharset = System.getProperty("sharing.expectedCharset");
        if (expectedCharset != null) {
            assertEquals(expectedCharset, charset.name());
        }
        assumeTrue(charset.equals(UTF_8) || charset.equals(US_ASCII));
        // Both checksums were obtained from the published 1.2.1 JAR.
        String expected = charset.equals(UTF_8) ? "13d225e4bbed53da9ee45730eb940686" : "5a205f2f05a7f049a626622e3f29bf9e";

        assertEquals(expected, SecretChecksumCalculator.calculateChecksum(parameters, secret));
        assertEquals(expected, SecretChecksumCalculator.calculateChecksum(reversed, secret));
        assertEquals("https://example.org/import?course=1&z+space=a%2Bb%2F%F0%9F%90%8D&a=Gr%C3%BC%C3%9Fe+%26+%2B&checksum=" + expected,
                SecretChecksumCalculator.constructParamURL("https://example.org/import?course=1", parameters, secret));
    }

    @Test
    void verifiesSignaturesExactly() {
        String secret = "abcdefg";
        var parameters = Map.of("apiBaseURL", "https://sharing.uibk.ac.at/api", "returnURL", "https://sharing.uibk.ac.at");
        String checksum = "b67abbc4593c040262df569c89ab5bf0";
        assertTrue(SecretChecksumCalculator.checkChecksum(parameters, secret, checksum));
        assertFalse(SecretChecksumCalculator.checkChecksum(parameters, secret + "!", checksum));
        assertFalse(SecretChecksumCalculator.checkChecksum(Map.of("returnURL", "different"), secret, checksum));
        assertFalse(SecretChecksumCalculator.checkChecksum(parameters, secret, checksum.toUpperCase(Locale.ROOT)));
        assertFalse(SecretChecksumCalculator.checkChecksum(parameters, secret, " " + checksum));
        assertFalse(SecretChecksumCalculator.checkChecksum(parameters, secret, "invalid"));
        assertFalse(SecretChecksumCalculator.checkChecksum(parameters, secret, ""));
        assertFalse(SecretChecksumCalculator.checkChecksum(parameters, secret, null));
    }

    @Test
    void acceptsEmptyParametersAndRejectsNullInputs() {
        var parameters = new LinkedHashMap<String, String>();
        assertEquals("https://example.org/import?checksum=5ebe2294ecd0e0f08eab7690d2a6ee69",
                SecretChecksumCalculator.constructParamURL("https://example.org/import", parameters, "secret"));

        assertThrows(NullPointerException.class, () -> SecretChecksumCalculator.calculateChecksum(null, "secret"));
        assertThrows(NullPointerException.class, () -> SecretChecksumCalculator.calculateChecksum(parameters, null));
        parameters.put("missing", null);
        assertThrows(NullPointerException.class, () -> SecretChecksumCalculator.calculateChecksum(parameters, "secret"));
        parameters.clear();
        parameters.put(null, "value");
        assertThrows(NullPointerException.class, () -> SecretChecksumCalculator.calculateChecksum(parameters, "secret"));
    }
}
