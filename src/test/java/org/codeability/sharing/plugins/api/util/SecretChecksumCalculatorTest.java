package org.codeability.sharing.plugins.api.util;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SecretChecksumCalculatorTest {

	@Test
	public void test() {
		String url = "https://artemis.uibk.ac.at/helloWorld";
		Map<String, String> params = new HashMap<>();
		params.put("returnURL", "https://sharing.uibk.ac.at");
		params.put("apiBaseURL", "https://sharing.uibk.ac.at/api");

		String secretKey = "abcdefg";

		String hexChecksum = SecretChecksumCalculator.calculateChecksum(params,
				secretKey);

		final String expectedCheckSum = "b67abbc4593c040262df569c89ab5bf0";
		Assertions.assertEquals(expectedCheckSum,
				hexChecksum);

		Assertions.assertTrue(SecretChecksumCalculator.checkChecksum(params,
				secretKey, expectedCheckSum));

		String resultedURL = SecretChecksumCalculator.constructParamURL(url,
				params, secretKey);

		Assertions.assertTrue(resultedURL.contains(expectedCheckSum));

		Assertions.assertEquals(
				"https://artemis.uibk.ac.at/helloWorld?apiBaseURL=https%3A%2F%2Fsharing.uibk.ac.at%2Fapi&returnURL=https%3A%2F%2Fsharing.uibk.ac.at&checksum=b67abbc4593c040262df569c89ab5bf0",
				resultedURL);

	}

}
