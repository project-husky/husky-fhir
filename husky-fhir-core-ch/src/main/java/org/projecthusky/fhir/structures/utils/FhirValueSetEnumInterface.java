/*
 * This code is made available under the terms of the Eclipse Public License v1.0
 * in the github project https://github.com/project-husky/husky there you also
 * find a list of the contributors and the license information.
 *
 * This project has been developed further and modified by the joined working group Husky
 * on the basis of the eHealth Connector opensource project from June 28, 2021,
 * whereas medshare GmbH is the initial and main contributor/author of the eHealth Connector.
 *
 */
package org.projecthusky.fhir.structures.utils;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.hl7.fhir.r4.model.CodeableConcept;
import org.hl7.fhir.r4.model.Coding;
import org.projecthusky.fhir.core.ch.enums.LanguageCode;

/**
 * An interface for all FHIR value set enums.
 *
 * @author Quentin Ligier
 **/
public interface FhirValueSetEnumInterface {

	/**
     * Returns the code system, as used in FHIR.
     */
    @NonNull
    String getFhirSystem();

    /**
     * Returns the enum value as a FHIR Coding.
     */
    @NonNull
    Coding getCoding();

    /**
     * Returns the enum value as a FHIR CodeableConcept.
     */
    @NonNull
    CodeableConcept getCodeableConcept();

    /**
     * Returns the enum value as a FHIR Coding, translated in the requested language.
     */
    @NonNull
    Coding getCoding(final LanguageCode languageCode);

    /**
     * Returns the enum value as a FHIR CodeableConcept, translated in the requested language.
     */
    @NonNull
    CodeableConcept getCodeableConcept(final LanguageCode languageCode);

    /**
     * Compares the enum value to the given FHIR Coding.
     *
     * @param coding The FHIR Coding to be compared.
     * @return {@code true} if they have the same system and value, {@code false} otherwise.
     */
    boolean isEqualTo(final Coding coding);

	/**
	 * Gets the code system identifier.
	 *
	 * @return the code system identifier.
	 */
	@NonNull
	String getCodeSystemId();

	/**
	 * Gets the code system name.
	 *
	 * @return the code system name.
	 */
	@NonNull
	String getCodeSystemName();

	/**
	 * Gets the code value as a string.
	 *
	 * @return the code value.
	 */
	@NonNull
	String getCodeValue();

	/**
	 * Gets the display name defined by the language param.
	 *
	 * @param languageCode The language code to get the display name for, {@code null} to get the default display name.
	 * @return the display name in the desired language.
	 */
	@NonNull
	String getDisplayName(@Nullable LanguageCode languageCode);

	/**
	 * Gets the value set identifier.
	 *
	 * @return the value set identifier.
	 */
	@NonNull
	String getValueSetId();

	/**
	 * Gets the value set name.
	 *
	 * @return the value set name.
	 */
	@NonNull
	String getValueSetName();

	@NonNull
	String name();

//	@NonNull
//	Coding getCoding(LanguageCode languageCode);
//
//	@NonNull
//	CodeableConcept getCodeableConcept(LanguageCode languageCode);
}
