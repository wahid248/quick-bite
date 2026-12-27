// Shared conventions for every module that contains Java code.
// Applied per-module via: id("quickbite.java-conventions")
//
// java-library (not plain java) so modules can expose an `api` surface
// deliberately instead of leaking everything through `implementation`.

plugins {
    `java-library`
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
