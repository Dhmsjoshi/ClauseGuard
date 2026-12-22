# Active Context

## Current Focus
Starting **Level 1, Step 1**: Project setup with MySQL (`com.mysql:mysql-connector-j`) and creating `BaseAuditableEntity`, `DocumentEntity`, and `DocumentRepository`.

## Immediate Next 2 Steps
1. Create `clauseguard_db` in local MySQL, configure `application.properties`, and verify `mvn spring-boot:run` starts cleanly.
2. Create `BaseAuditableEntity` (`@MappedSuperclass`, `Instant` timestamps), `DocumentEntity` (using MySQL `LONGTEXT` for `raw_text`), and `DocumentRepository` in Plan Mode first.

## Notes / Rules for Cline
- Always start in **Plan Mode** and explain which files you will create/edit.
- Use `com.mysql:mysql-connector-j` (let Spring Boot manage the version).
- All JPA entities must extend `BaseAuditableEntity` and use `java.time.Instant` for timestamps.
- Do not modify already-tested files unless explicitly asked.
- Never hardcode database passwords or API keys.
