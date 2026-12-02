package org.projecthusky.fhir.core.ch.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FhirSystemTest {

	@BeforeEach
	void setUp() throws Exception {
	}

	@Test
	void test() {
		assertEquals("urn:oid:2.16.756.5.30.1.123.100.2.1.1", FhirSystem.ZSR);
		assertEquals("urn:oid:2.51.1.1", FhirSystem.GTIN);
		assertEquals("urn:oid:2.16.756.5.30.1.123.100.1.1.1", FhirSystem.VEKA);
	}

}
