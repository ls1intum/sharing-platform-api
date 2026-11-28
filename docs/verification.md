# Verification and dependency review

## Library comparison

The baseline is the published `org.codeability:SharingPluginPlatformAPI:1.2.1`. Maven 3.10.2 resolved both runtime graphs from their consumer POMs. The byte totals sum the downloaded JAR files, including the API JAR. The OSV Scanner 2.7.1 results reflect the production SBOMs on 2026-11-28. They are dependency advisory matches rather than an assessment of whether application code reaches an affected path.

| Measure | Published 1.2.1 | 2.0.0 candidate |
| --- | ---: | ---: |
| Main JAR | 43,646 B | 47,659 B |
| Direct production dependencies | 3 | 1 |
| Additional transitive production dependencies | 27 | 0 |
| Runtime classpath including API JAR | 31 JARs, 9,180,410 B | 2 JARs, 131,871 B |
| OSV advisory matches | 17 | 0 |
| Java class-file major version | 55 (Java 11) | 69 (Java 25) |
| REST protocol | 1.2.1 published baseline | Matches the tested 1.2.1 request, response and checksum fixtures |

The standalone runtime shrinks by **9,048,539 bytes (98.6%)**. The record-based JAR is 4,540 bytes larger than the compact bean-based candidate. It bundles the license and retains source filenames and stack-trace line numbers. Local-variable debug tables are omitted, and CI publishes the OpenAPI file alongside the JARs. The 17 baseline matches affect Commons Lang (1), Jackson Core 2 (4), and Jackson Databind 2 (12). The old graph also contained dependencies with MIT, BSD, EPL, and other license declarations. The candidate’s only production dependency declares Apache-2.0.

| Dependency or family | Disposition |
| --- | --- |
| GitLab4J 5.8.0 | Replaced the public visibility type with `ProjectVisibility`. |
| Jersey, HK2, Apache HTTP components, JAX-RS, JAXB, injection, activation, MIME and related support libraries | Removed from the library’s graph with GitLab4J. |
| Commons Lang 3.17.0 | Replaced string utilities with the JDK. |
| Jackson Annotations 2.23 | Retained for explicit wire names, enum and scalar mapping, and null handling. Jackson 3 uses this same artifact. Removing it would shift custom JSON configuration to each consumer. |
| Jackson 3.3.0 | Databind and its transitive Core are used only in tests. The build rejects Jackson 2 Core and Databind. |
| JUnit Jupiter 6.1.3 | API, parameterization and test engine are test-scoped. Their resolved support libraries are JUnit Platform Commons and Engine, OpenTest4J, API Guardian and JSpecify 1.0.1. Parameterization could be replaced with hand-written loops, at the cost of independently reported test cases. |
| EqualsVerifier and old build tooling | Removed EqualsVerifier, the legacy GitLab publication configuration, and unused reporting and IDE plugins. Maven Wrapper, the remaining build plugins and the Central Portal release plugin use stable versions. |

Two clean JDK 25 builds produced byte-identical main, sources and Javadoc JARs. The build gate was also checked by attempting to add GitLab4J in test scope and Commons Lang in production scope. It rejected both. A local Central dry run produced the signed bundle with checksums for the POM and all three artifacts without uploading it.

## Artemis comparison

Measured against Artemis develop commit `d8fc4519563de28366e80edd77d2020a2c7a5157`, which includes the existing [dependency exclusions](https://github.com/ls1intum/Artemis/pull/14820). The baseline and candidate use Gradle’s resolved `runtimeClasspath` under `-Pprod`. The server artifact comparison uses `./gradlew -Pprod -Pwar bootWar -x webapp` on both sides, with the client build excluded to isolate the server. The runtime task sums the lengths of all resolved JAR files, including separately resolved variants. The WAR sizes include packaging and generated build metadata.

| Measure | Before | After | Reduction |
| --- | ---: | ---: | ---: |
| Resolved production runtime JARs | 483 | 482 | 1 |
| Resolved production runtime bytes | 378,040,373 | 377,250,722 | 789,651 B |
| Server WAR bytes | 405,973,387 | 405,183,571 | 789,816 B |

The only resolved artifact changes were the API replacement and removal of the 793,664-byte GitLab4J JAR. WAR inspection confirmed removal of GitLab4J and the absence of the Jersey client, HK2 injection, MIME, Javassist, and Jackson JAXB adapter JARs. Artemis's existing runtime hygiene check now rejects GitLab4J.

Artemis still uses its shared Jackson, Commons Lang, HTTP, Jakarta REST, and Jersey Common dependencies. The resolved graph links Jackson 2 to independent consumers including Eureka, Docker Java, JJWT, the OpenAI SDK, and LTI. A future Jackson 2 removal depends on upgrades or migrations in those consumers. Jersey Common and its OSGi resource locator could be revisited if Artemis replaces its JAX-RS exception and URI builder usage and verifies Eureka without Jersey. Those changes are independent of the Sharing Platform migration.

The Artemis checkout ran `verifyRuntimeClasspathHygiene` and `./gradlew test -x webapp --tests '*Sharing*Test' --tests '*ArchitectureTest'`. All 106 sharing tests passed, including the programming exercise import and export suites. The architecture selection passed with 1,316 successes and 10 skips.

## Interoperability scope

The JSON fixtures are representative payloads serialized with the published 1.2.1 JAR. The suite verifies them with Jackson 3 and compares checksums captured from 1.2.1 for UTF-8 and US-ASCII JVM defaults. It covers the platform’s timestamp variants, enum capitalization, malformed input, omitted fields, explicit nulls, legacy exercise IDs, and defensive copies in the records. Three private constructor inputs preserve defaults for omitted fields in plugin configurations, search queries, and search results. Jackson binds omitted record constructor arguments to null or zero without those inputs. The platform server source at `4fe27336ddd21452b9dd0974e821a03ec6bad806` confirms the connector routes and the location of its internal visibility mapping. The public basket endpoint returned an empty HTTP 200 response for an unknown token. End-to-end verification with the live platform requires an issued API key and a registered, reachable Artemis instance.
