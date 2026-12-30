# ClauseGuard — Progress Tracker

## Level 1 (Laptop Only — MySQL, Zero AI, Zero Deployment)
- [x] Spring Boot project initialized (`mysql-connector-j`, Flyway) & `git init` done
- [x] Local MySQL database `clauseguard_db` created & `application.properties` configured with env vars & Flyway (`spring.jpa.hibernate.ddl-auto=validate`, `src/main/resources/db/migration/V1__create_documents_table.sql`)
- [x] `BaseAuditableEntity` (`@MappedSuperclass` with `id`, `createdAt`, `updatedAt` as `Instant`)
- [x] `DocumentEntity` (extends `BaseAuditableEntity`) + `DocumentRepository` created
- [x] Custom unchecked exceptions + `GlobalExceptionHandler`
- [x] `PdfTextExtractor` service + unit test (Tested & Committed)
- [x] `DocumentResponse` DTO record + `DocumentService` (Tested & Committed)
- [ ] `DocumentController` (`POST /api/documents/upload`, `GET /api/documents`, `GET /api/documents/{id}`)
- [ ] Tested with Postman & `mvn test` passes

## Level 2 (AI Layer on MySQL)
- [ ] `ClauseFindingEntity` (extends `BaseAuditableEntity`) + `ClauseFindingRepository`
- [ ] `ContractAnalysisClient` interface + `GeminiAnalysisClient`
- [ ] Verbatim quote checker + deterministic `RiskScorer` + unit tests
- [ ] `POST /api/documents/{id}/analyze` endpoint
- [ ] Simple `index.html` upload & results UI

## Level 3 (Deploy)
- [ ] Deploy Spring Boot + MySQL to Railway + live URL verified
- [ ] README with architecture diagram + 90-sec demo video
