# JOURNEY

Progress, architecture decisions, and conventions for QuickBite.
Newest entries first.

## Conventions

- **Kotlin DSL everywhere** (`settings.gradle.kts`, `build.gradle.kts`). No
  Groovy build scripts.
- **No root `subprojects {}` blocks.** Shared build configuration lives in
  the `buildSrc` convention plugin `quickbite.java-conventions`, applied
  explicitly by each code-bearing module. Aggregator projects (`:backend`,
  `:backend:modules`) contain no code and get no plugins.
- **The Spring Boot plugin applies only to `:backend:app`** (the executable).
  Domain modules are libraries: they apply `io.spring.dependency-management`
  and import the `spring-boot-dependencies` BOM explicitly (see the BOM-import
  gotcha below), so versions come from the BOM without the Boot machinery.
- **Version catalog policy:** plugin versions are pinned in
  `gradle/libs.versions.toml`; library entries carry no version because the
  Boot BOM manages them. Never re-introduce version placeholders. Library
  entries are added only alongside the build-script declaration that uses
  them — the catalog mirrors the build, not the roadmap (unused entries
  trigger IDE warnings; planned dependencies live in the Roadmap below).
- **Module dependencies:** `:backend:app` may depend on domain modules;
  domain modules never depend on `:backend:app` or on each other. Cross-module
  communication goes through explicit interfaces.
- Public repo: no personal or machine-specific content. Tooling config that
  belongs to a developer's machine lives outside the repo.

## Decisions

### 2026-12-27 — Build restructure

- Replaced the root `subprojects {}` block with a `buildSrc` convention
  plugin. The old block applied the `java` plugin to aggregator projects with
  no sources, producing stray `build/` outputs; a convention plugin is
  opt-in, typed, and self-documenting.
- Split plugin responsibilities: Boot plugin (bootJar, executable) on `:app`
  only; dependency-management (BOM) on all Java modules. Alternative rejected:
  Boot plugin everywhere — it would produce bootJar tasks and runtime
  assumptions in pure library modules.
- Removed all versions from catalog library entries; the Spring Boot BOM
  (4.2.1) is the single source of truth for dependency versions. Eliminates
  the version-drift class of errors entirely.
- Pinned and verified against Maven Central: Spring Boot 4.2.1,
  dependency-management plugin 1.1.7.
- BOM-import gotcha, caught during resolution testing: the
  `io.spring.dependency-management` plugin does NOT import the Boot BOM by
  itself — only the Boot Gradle plugin auto-registers `spring-boot-dependencies`.
  Versionless catalog entries in library modules therefore failed to resolve
  until each module declared the import explicitly:
  `dependencyManagement { imports { mavenBom("...spring-boot-dependencies:...") } }`.
- Verification note: `gradlew :backend:tasks` lists child tasks (bootRun,
  dependencyManagement, …) because Gradle's `tasks` report aggregates
  subprojects — a reporting artifact, not a plugin leak. The aggregators
  themselves apply no plugins; only `:backend:app` carries the Boot machinery.
- Dropped Lombok, standalone JUnit/Mockito entries from the catalog: nothing
  uses them yet, and `spring-boot-starter-test` already brings a managed,
  compatible JUnit/JUnit-Platform/Mockito stack. Lombok can be added back
  when (if) code needs it, after verifying Java 25 support.

### 2026-12-27 — Tooling config moved out of the repo

Machine-specific OpenCode config (local inference provider, permission rules)
moved to the developer's global config; the repo no longer carries
`opencode.json` and gitignores it. Repo-level config files are reserved for
shareable, project-specific settings.

## Roadmap

1. **Phase 1 — Foundation:** application skeleton, restaurant domain module,
   PostgreSQL + Flyway
2. **Phase 2 — Core domain:** customers, orders, drivers; Redis; testing
   strategy
3. **Phase 3 — Scale hardening:** load testing, performance
4. **Phase 4 — Distribution:** service extraction where justified, Kubernetes,
   AWS

## Progress

- [x] Gradle multi-module scaffold (Kotlin DSL, version catalog, convention plugin)
- [x] Module layout: `:backend:app`, `:backend:modules:restaurant`
- [x] Dependency resolution verified: every library version comes from the
      Boot BOM; no module pins a version it doesn't own
- [x] README aligned with the modular-monolith-first roadmap
- [ ] Application bootstrap: main class + first HTTP endpoint in `:backend:app`
- [ ] Restaurant domain slice: model, repository, service, controller
- [ ] PostgreSQL + Flyway wiring
- [ ] `:backend:common` module (add to `settings.gradle.kts` when it gets code)
