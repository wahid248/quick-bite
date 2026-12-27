// Root build: coordinates only. No plugins are applied here on purpose.
//
// Shared Java configuration lives in the buildSrc convention plugin
// (quickbite.java-conventions), which code-bearing modules apply explicitly.
// A root `subprojects {}` block is avoided: it would also hit aggregator
// projects like :backend and :backend:modules, which contain no code.

group = "com.quickbite"
version = "1.0-SNAPSHOT"
