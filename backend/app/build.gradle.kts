plugins {
    alias(libs.plugins.quickbite.java.conventions)
    alias(libs.plugins.spring.dependency.management)
    // The Boot plugin (bootJar + Boot BOM alignment) belongs ONLY on the
    // executable module. Domain modules are libraries: they get managed
    // dependency versions via dependency-management, not the boot machinery.
    alias(libs.plugins.spring.boot)
}

dependencies {
    implementation(project(":backend:modules:restaurant"))

    implementation(libs.spring.boot.starter.webmvc)
    implementation(libs.spring.boot.starter.validation)

    testImplementation(libs.spring.boot.starter.test)
}
