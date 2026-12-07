# Release Notes KOB Testsuite

## Release 2.0.6 (ePA 3.1.3)
* Fixed path checks in TF5, TF7 and TF12 to allow optional query parameters (e.g. _count, _offset), consistent with all other test cases.
* Update tiger-on-fhir to version 1.3.0
* Update tiger to version 5.0.0

## Release 2.0.5 (ePA 3.1.3)

* TF6: The strength validation now accepts 4.6 mg Benazepril (ABDATA) as well as 5 mg Benazepril hydrochlorid (BfArM), consistent with TF1.

## Release 2.0.4 (ePA 3.1.3)

* Updated the Wirkstoff/ASK code validation for the eML (TF6) test case to accept any matching active ingredient name with a mandatory (but not value-checked) ASK code.
* Remove the display-name check from the PZN assertion in TF6 to match TF1, which only validates system and code.

## Release 2.0.3 (ePA 3.1.3)

* Fixed: Host header was being overwritten by the target IP when forwardToProxy is configured; added preserveHostHeader: true to all proxy routes to resolve this.
* The check for optional meta profile data was removed in test cases TF01, TF02, TF06, TF08, TF09, and TF10, as this data is not mandatory.
* Updated ASK validation: accept "Benazepril" name match, allow 20 mg or 18,42 mg strength, and require a mandatory (not code-specific) ASK coding.
* Removed X-Request-ID header validation, as this header is optional for ePA clients.

## Release 2.0.2 (ePA 3.1.3)

* Made the ICD-10-GM validation in `tf01` optional: skipped when absent, fully validated when present.
* Extended the FHIR mapping guidance (README, ch. 7) to cover the remaining create, update and delete request operations.
* Fixed the WorkflowUI test order by enforcing the alphabetical Maven Failsafe run order.
* Renamed KOB feature files from `tf1`-`tf9` to `tf01`-`tf09` so generated driver classes follow the intended order consistently across platforms.

## Release 2.0.1 (ePA 3.1.3)

* Upgrade to Tiger 4.4.3, fixes server certificate mismatch
  * see [release notes](https://github.com/gematik/app-Tiger/blob/master/ReleaseNotes.md) for details
* Updated Tiger Testsuite Validator to version 1.2.1
* Refactored Test Case 12 to be optional for systems under test that are unable to create prescriptions themselves (e.g., AVS).
* Refactored Test Case 6 to accept multiple "Handelsname" variants from different data sources, including "Benazepril AL 5 mg Filmtabletten 98 Stk.", "Benazepril AL 5 mg Filmtabletten" (BfArM AMIS), "BENAZEPRIL AL 5 MG FILMTABL 98 ST" (IFA), and "Benazepril AL 5mg Filmtab" (ABDA), while still ensuring that the "Handelsname" contains the correct active ingredient and strength.

## Release 2.0.0 (ePA 3.1.3)

Stable release based on 2.0.0-RC7. No changes since RC7.
For details see release candidates RC1–RC7 below.

## Release 2.0.0-RC7 (ePA 3.1.3)
* Added validation for all mandatory ICD-10-GM coding attributes in MedicationRequest.reasonCode: system, version, code, and display.
* Updated the TF1 user instructions to include the correct display text for ICD-10-GM code I11: “Hypertensive heart disease”.
* Refactored and reordered the validation steps in Test Case 12 to improve readability and ensure a logical validation flow.
* Refactored ICD-10-GM code validation: now accepts subcategory codes (e.g. I11.0, I11.9) in addition to the base code I11 by using `startsWith` instead of exact match.

## Release 2.0.0-RC6 (ePA 3.1.3)
* Added test case 12
* Updated tiger on 4.4.1
* Updated the ASK code for "Benazepril hydrochloride" from 22686 to 23413

## Release 2.0.0-RC5 (ePA 3.1.3)
**Note:** Version 2.0.0-RC4 was skipped due to missing version tag updates in feature files and docker-compose.

* Improved FHIRPath validation
* Refined validation rules: removed the fixed Tbl. unit, made display optional, and aligned text checks with the test instructions
* Updated tiger-on-fhir to version 1.2.17
* Added test cases 8, 9, 10, 11

## Release 2.0.0-RC3 (ePA 3.1.3)
* Validation for add-eML, add-eMP, and update-eMP now supports both XML and JSON formats.

## Release 2.0.0-RC2 (ePA 3.1.3)
* Fixed Docker startup failures caused by complex Cucumber tag expressions by using CUCUMBER_FILTER_TAGS instead of MAVEN_OPTS.

## Release 2.0.0-RC1 (ePA 3.1.3)

* The updated list of KOB test cases for ePA 3.1.3 dgMP must be executed for both medical record systems (IBM and RISE) in the RU-REF environment.
  * following [IOP-Anforderungen gemäß § 385 SGB V - im Rahmen der ePA für alle – Medication Service  
    (ePA 3.1.3)](https://www.ina.gematik.de/fileadmin/user_upload/IOP-Afo_ePAfa_V2.0.1.pdf)
* Included test cases in this release candidate:
  * Testfall 1: eMP-Eintrag hinzufügen
  * Testfall 2: eMP-Eintrag aktualisieren
  * Testfall 3: Medikationsplan anzeigen
  * Testfall 4: Medikationsplan gerendert anzeigen (PDF)
  * Testfall 5: eMP-Chronologie abrufen
  * Testfall 6: eML-Eintrag hinzufügen
  * Testfall 7: Medikationsliste anzeigen

* Upgrades
  * Upgrade to Java 21
  * Upgrade to Tiger 4.3.2
    * see [release notes](https://github.com/gematik/app-Tiger/blob/master/ReleaseNotes.md) for details

## Release 1.0.8

* Fixed findAvailableHosts error, caused by incorrect proxy usage

## Release 1.0.7

* Upgrade to Tiger 3.7.9, fixes failed Titus-Uploads
  * see [release notes](https://github.com/gematik/app-Tiger/blob/master/ReleaseNotes.md) for details

## Release 1.0.6
* The KOB test case must now be executed for both medical record systems (IBM and RISE) in RU-REF environment.
* Fixed default HTTPS port for tiger proxy from 433 to standard 443
* Updated license information
* Upgrade to Tiger 3.7.7
  * see [release notes](https://github.com/gematik/app-Tiger/blob/master/ReleaseNotes.md) for details

## Release 1.0.5 (KOB Stufe 2)
* Upgrade to Tiger 3.7.5
  * see [release notes](https://github.com/gematik/app-Tiger/blob/master/ReleaseNotes.md) for details
* The screenshots uploaded to get the KOB certificate should show medical prescriptions as described in [ReadMe Section "Einzustellende E-Rezepte"](README.adoc) for both medical record systems (IBM and RISE).


## Release 1.0.4

* Upgrade to Tiger 3.6.0
  * see [release notes](https://github.com/gematik/app-Tiger/blob/master/ReleaseNotes.md) for details
  * Bugs
    * During a TLS-Handshake the Tiger-Proxy no longer signals HTTP/2-support in the ALPN
* Docker container now uses the user “kobtest” (non-root)
* Updated PS test driver openAPI

## Release 1.0.3

* Updated 
  * added check for HTTP Header `x-useragent` in outer HTTP request (not VAU encrypted part) within KOB and optional testcase
  * added regex check for HTTP Header `x-useragent` in inner HTTP request within optional testcases
  * checking HTTP header field name `x-useragent`, `x-insurantid` & `VAU-nonPU-Tracing` is now case-insensitive (as in standard RFC-9110 Section-5.1 )
* Bugs
  * Fixed missing correction in testcase for IBM and RISE resp.

## Release 1.0.2

* Upgrade to Tiger 3.4.6
* Test execution with maven uses .env configuration to filter tests and starts with `mvn clean verify`  
* Bugs
  * Allow content-type text/html with specified charset in backend response for eML as XHTML (GH-21)
  * Remove run.sh script due to issues during git checkout and modified line endings (GH-20)
  * Corrected custom error messages
  * Corrected OPTIONAL/Optional spelling, leading to a failed report upload if failing the non-KOB-testcases
  * Settings.xml is mapped to maven folder .m2 of the root user
* Extended descriptions in Readme for Forward Proxy and GIT configuration (HowTo)

## Release 1.0.1

* Added corrected NO-PROXY flag for AS-Selector
* Added preparation test step to check if health record systems are reachable (now visible in Workflow UI)
* Rework docker container handling (issues with access rights)
  * Remove access from docker container to host system. Thus, the report has to be copied from container to host system manually (please see Readme)
  * Test report will be moved to extra docker volume `kob-testsuite-report` after finishing the testsuite
  * Copy report zip file from container to host system (please see Readme)

## Release 1.0.0

* Initial version to get KOB certification 
* New static identity (server cert) for localhost fqdn
* Issue accessing the test report with docker fixed

## Release 0.6.5

* Server-TLS-Suites now conforming to specified values
  * TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256
  * TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384
* Fix Login testcase with IDP endpoint url - currently accept internet and TI endpoint 
* Added FAQ section in ReadMe
  * How to get TGR file for service desk tickets from docker container
  * How to get rid of `/.m2/repository/org` issue when starting the docker container

## Release 0.6.4

* Bugfix for IP-Selector
* Selected test for docker container is configured via `.env` file
* Fixed docker execution issues
  * missing user rights inside docker container (throwing exception)
    - different user than root is used due to security reasons
  * added settings.xml to optional configure a proxy server for maven inside the container
    & thus added new section in ReadMe
* Fixed error message when checking availability of health record system IPs

## Release 0.6.3

* Added TLS-RU-certificates for AS-servers
* Added message for screenshot creation
* IP-Selection for epa-as-1.dev now works correctly
* Refactor KOB testcase
  * run KOB testcase at least against one health record system (IBM and/or RISE)
  * Necessary to define one KVNR for each health record system (kob.yml)
* Refactor optional testcases
  * modified to match at least one health record system 

## Release 0.6.2

* Refactor testcase
  * add check in general if message contain VAU-nonPU-Tracing http header and correct PU flag in VAU header
  * add check if FHIR or Render path was in request
  * remove checks that EGK card is available and a screenshot has to be placed inside testsuite repo
  * remove checks that the accept http header is given in a request
  * add checks that the http header for x-insurantid is as configured and x-useragent is given in inner http request
  * fixed check that the correct content-type header in inner http response is given
* Extend / Rewrite several section in ReadMe
  * setup in general
  * necessary testsuite & routing configurations
  * KOB with TITUS

## Release 0.6.1

* internal release

## Release 0.6.0

* Update Tiger Libs to v3.4.4
* Use docker image for kob-testsuite from DockerHub
* Added more details to ReadMe

## Release 0.5.0

* Initial Release
