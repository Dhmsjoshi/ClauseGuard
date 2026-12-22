# ClauseGuard — Architecture & Engineering Standards

## Tech Stack
- Java 21 LTS, Maven, Spring Boot 4.2.1
- DB: **MySQL** (`com.mysql:mysql-connector-j`, version managed by Spring Boot)
- Migrations: **Flyway** (`flyway-core`, `flyway-mysql`) with `spring.jpa.hibernate.ddl-auto=validate`
- PDF Extraction: Apache PDFBox 3.0.8
- AI Integration (Level 2): Spring Boot `RestClient` + Gemini API behind `ContractAnalysisClient` interface
- Testing: JUnit 5, Spring Boot Test, Mockito
- Deployment (Level 3): Railway (Web Service + MySQL)

## Strict Layer & Data Rules (SOLID & Clean Code)
- **Controller Layer:** Only accepts/returns DTOs (Java `record`s). Never exposes JPA `@Entity` classes.
- **Service Layer:** Business logic, orchestration, validation, mapping (`Entity <-> DTO`).
- **Repository Layer:** Spring Data JPA interfaces working ONLY with `@Entity` classes.
- **Design Patterns:**
    - **Adapter Pattern:** `ContractAnalysisClient` interface -> `GeminiAnalysisClient` implementation.
    - **Single Responsibility:** Separate `PdfTextExtractor`, `RiskScorer`, and `DocumentService`.
- **Exceptions:** Unchecked custom exceptions (`extends RuntimeException`) handled centrally in `GlobalExceptionHandler` (`@RestControllerAdvice`).
    - `DocumentNotFoundException` (404)
    - `InvalidDocumentException` (400)
    - `PdfExtractionException` (422)
    - `AiAnalysisException` (502)

## Database & Auditing Conventions
- Keep MySQL credentials strictly in environment variables (`${DB_URL}`, `${DB_USERNAME}`, `${DB_PASSWORD}`) with local defaults in `application.properties` (never commit real passwords).
- Local DB name: `clauseguard_db`.
- **Migrations (`src/main/resources/db/migration/V1__create_documents_table.sql`):** Schema managed via Flyway.
- **Base Entity (`@MappedSuperclass`):** All entities extend `BaseAuditableEntity` containing:
    - `id` (`BIGINT`, PK, `AUTO_INCREMENT`, `GenerationType.IDENTITY`)
    - `createdAt` (`java.time.Instant` -> MySQL `DATETIME(6)`, `NOT NULL`, `updatable = false`)
    - `updatedAt` (`java.time.Instant` -> MySQL `DATETIME(6)`, `NOT NULL`)
- **Timestamp Rule:** Always use `java.time.Instant` (UTC) for audit timestamps. Use `LocalDate` only for calendar-only business dates (e.g., lease start date) if added later.

## Database Schema (MySQL)
### `documents` table (`DocumentEntity extends BaseAuditableEntity`)
- Inherited: `id`, `created_at`, `updated_at`
- `file_name` (`VARCHAR(255)`, `NOT NULL`)
- `status` (`VARCHAR(30)`, `NOT NULL`: `UPLOADED`, `ANALYZED`, `FAILED`)
- `risk_score` (`INT`, nullable in Level 1)
- `raw_text` (`LONGTEXT`)

### `clause_findings` table (`ClauseFindingEntity extends BaseAuditableEntity` — Level 2)
- Inherited: `id`, `created_at`, `updated_at`
- `document_id` (`BIGINT`, FK -> `documents.id`)
- `clause_type` (`VARCHAR(50)`: `AUTO_RENEWAL`, `LOCK_IN_PERIOD`, `PENALTY`, `NOTICE_PERIOD`, `DATA_SHARING`)
- `severity` (`VARCHAR(20)`: `LOW`, `MEDIUM`, `HIGH`)
- `summary` (`VARCHAR(500)`)
- `exact_quote` (`TEXT`)
- `verified_in_source` (`BOOLEAN`)
