plugins {
    alias(libs.plugins.quickbite.java.conventions)
    alias(libs.plugins.spring.dependency.management)
}

// The Boot plugin (:backend:app only) auto-imports the spring-boot-dependencies
// BOM. Library modules don't get that for free, so declare the import
// explicitly — that's what makes the versionless catalog entries resolve.
dependencyManagement {
    imports {
        mavenBom("org.springframework.boot:spring-boot-dependencies:${libs.versions.spring.boot.get()}")
    }
}

dependencies {
    implementation(libs.spring.boot.starter)

    testImplementation(libs.spring.boot.starter.test)
}
