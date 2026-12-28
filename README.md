# Java SOLID Film Project

A console-based film management system developed as my first Java course project in 2025, during my Computer Engineering studies at Istanbul Topkapı University.

This team project represents my early experience writing Java and applying object-oriented programming and SOLID design principles. The original source structure and Turkish class names have been preserved as a learning milestone. The public edition replaces the original hard-coded administrator identifiers with fictional demo credentials.

## Features

- User registration, sign-in, profile display and account removal
- Administrator sign-in, user listing, film addition and removal
- Film catalog with ten film genres and fourteen initial sample entries
- Genre-based listing and film selection
- Simulated film viewing and view-count tracking
- Basic and detailed film statistics

The application uses in-memory collections. It does not stream video or use a database; sample film metadata is not verified against external sources.

## SOLID principles

| Principle | Implementation in the 2025 code |
| --- | --- |
| Single Responsibility (SRP) | `AdminManager`, `KullaniciManager`, `IzlemeManager`, and `FilmIstatistikService` separate authentication, users, viewing, and statistics. Some managers still mix console I/O with business logic. |
| Open/Closed (OCP) | The abstract `Film` class supports genre-specific subclasses that override `filmBilgisi()`. Adding a new genre also requires changes to the enum and selection logic, so OCP is only partially achieved. |
| Liskov Substitution (LSP) | Genre-specific classes extend `Film` and can be processed through the common `Film` type in catalog and viewing operations. |
| Interface Segregation (ISP) | `IFilm` defines film information, while `Izlenebilir` defines viewing operations. |
| Dependency Inversion (DIP) | Abstract types and constructor injection are used in parts of the application, but menus still depend on concrete managers; full DIP is not implemented. |

## Java concepts practiced

- Abstraction through `Film` and `BaseMenu`
- Encapsulation through private fields and getters
- Inheritance through ten genre subclasses and the `Admin`/ `Kullanici` relationship
- Polymorphism through overriding `filmBilgisi()`
- Method overloading in `FilmIstatistikService.izlenmeBilgisiYaz()`
- Composition through `Film` and `IzlemeBilgisi`
- Interfaces, enums, collections, exception handling and constructor injection

## Project structure

```text
src/
├── Main.java    # Entry point
├── manager/     # Film, user, admin, viewing and statistics logic
├── modeller/    # Domain classes, interfaces and enums
└── ui/          # Turkish-language console menus
```

## Running locally

Use a JDK (17 or newer recommended). No external dependencies are required.

**PowerShell (Windows)**

```powershell
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object FullName
javac -encoding UTF-8 -d out $files
java -cp out Main
```

**Linux/macOS**

```bash
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out Main
```

Alternatively, open the repository in IntelliJ IDEA, mark `src` as the sources root if necessary, and run `Main.java`.

For the administrator menu, use the fictional educational demo account `demo-admin-1` with number `1001`. Authentication is illustrative only and is not appropriate for production. Data is reset when the program exits.

## Project team (2025)

- Yuşa Tekdemir
- Belinay
- Hogir
- Kadir

Teammates are credited by the names available in the original source.

## About this repository

Original implementation: 2025 Java course team project. Published in 2026 as a historical portfolio project. The README and privacy cleanup were prepared for publication; the original application logic was not refactored. 
