package de.gematik.test.tiger.glue;

/*-
 * #%L
 * kob-testsuite
 * %%
 * Copyright (C) 2024 - 2026 gematik GmbH
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * *******
 *
 * For additional notes and disclaimer from gematik and in case of changes by gematik find details in the "Readme" file.
 * #L%
 */

import de.gematik.test.tiger.glue.fhir.FhirPathValidationGlue;
import io.cucumber.java.de.Und;
import io.cucumber.java.en.Then;

import lombok.extern.slf4j.Slf4j;
import net.serenitybdd.annotations.Steps;

@Slf4j
public class KobFhirValidationGlue {

    private static final String DEFAULT_BODY_PATH = "$.body.decrypted.body";
    private static final String DEFAULT_CONTENT_TYPE_PATH =
            "$.body.decrypted.header.[~'Content-Type']";

    // @Steps: Serenity verwaltet die Instanz und umhüllt sie mit einem Reporting-Proxy,
    // sodass die delegierten FhirPathValidationGlue-Aufrufe als verschachtelte Schritte
    // (inkl. Status/Evidence) im Serenity-Report/der WorkflowUI erscheinen.
    @Steps private final FhirPathValidationGlue fhirPathValidationGlue = new FhirPathValidationGlue();

    @Then("FHIR request evaluates the FHIRPath {tigerResolvedString} with error message {tigerResolvedString}")
    @Und("FHIR request evaluiert FHIRPath {tigerResolvedString} mit Fehlermeldung {tigerResolvedString}")
    public void kobFhirRequestEvaluatesTheFhirPath(String fhirPath, String errorMessage) {
        fhirPathValidationGlue.tgrCurrentRequestWithContentTypeAtEvaluatesTheFhirPath(
                DEFAULT_BODY_PATH, DEFAULT_CONTENT_TYPE_PATH, fhirPath, errorMessage);
    }

    @Then("FHIR response evaluates the FHIRPath {tigerResolvedString} with error message {tigerResolvedString}")
    @Und("FHIR response evaluiert FHIRPath {tigerResolvedString} mit Fehlermeldung {tigerResolvedString}")
    public void kobFhirResponseEvaluatesTheFhirPath(String fhirPath, String errorMessage) {
        fhirPathValidationGlue.tgrCurrentResponseWithContentTypeAtEvaluatesTheFhirPath(
                DEFAULT_BODY_PATH, DEFAULT_CONTENT_TYPE_PATH, fhirPath, errorMessage);
    }
}