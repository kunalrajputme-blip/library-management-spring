# Library Management System — Spring Boot Edition

This is the Spring Boot evolution of the original [console-based Library Management System](https://github.com/kunalrajputme-blip/library-management-system.git). Same domain, same business rules — rebuilt to use Spring's IoC container instead of manual object wiring.

---

## What Changed From the Console Version

| Area | Console Version | Spring Boot Version |
|---|---|---|
| Object creation | `new BookRepository()` etc. in `Main.java` | Spring IoC container creates and manages all beans |
| Dependency wiring | Manually passed into constructors | Constructor injection — Spring resolves dependencies automatically |
| Business config (borrow limit) | Hardcoded `static final int` in `Member` | Externalized via `@ConfigurationProperties`, read from `application.properties` |
| Environment config | None — single hardcoded behavior | Profile-based config (`dev` / `prod`) with separate property files |
| Entry point | Console menu loop with `Scanner` | `CommandLineRunner` bean executes a test scenario on startup |
| Startup safety | No validation | `@PostConstruct` validates configuration and fails fast if invalid |

---

## Key Concepts Applied

- **Inversion of Control (IoC)** — the application no longer controls its own object creation; Spring's `ApplicationContext` does
- **Constructor Injection** — `LibraryService` declares what it needs; Spring supplies it
- **`@Repository` / `@Service`** — marks classes for Spring to detect, instantiate, and manage as singleton beans
- **`@ConfigurationProperties`** — groups related properties (`library.*`) into a single, type-safe class instead of scattered `@Value` injections
- **Spring Profiles** — `dev` and `prod` profiles provide different configuration (admin email, debug mode) without code changes
- **`@PostConstruct`** — validates critical configuration at startup, failing immediately rather than failing silently during normal operation
- **`CommandLineRunner`** — replaces the manual `Main.java` entry point, running a full test scenario (add book, register member, borrow, blocked re-borrow, return, view history) once the Spring context is fully loaded

---

## What Stayed the Same

- All model classes (`Book`, `Member`, `BorrowRecord`, `BorrowStatus`) — plain Java, no Spring dependency
- All custom exceptions — domain-specific, unchanged
- All business rules — borrow limits, duplicate checks, active-borrow validation
- Repository storage mechanism — still in-memory `HashMap`

This separation is intentional: Spring changes *how objects are created and wired*, not *what the business logic does*.

---

## Project Structure

```
src/main/java/com/library/
├── model/
├── repository/        (@Repository)
├── service/            (@Service)
├── exception/
├── config/             (@ConfigurationProperties)
└── LibraryApplication.java   (@SpringBootApplication + CommandLineRunner)

src/main/resources/
├── application.properties
├── application-dev.properties
└── application-prod.properties
```

---

## How to Run

1. Open in IntelliJ IDEA
2. Set active profile in `application.properties` (`spring.profiles.active=dev` or `prod`)
3. Run `LibraryApplication.java`
4. Observe the test scenario output in the console
