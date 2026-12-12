# Shopping Cart — Cucumber BDD Suite

CSE482 Automated Software Testing — Project Part A (Cucumber / BDD)

## Tech stack
- Java 17
- Maven
- Cucumber 7 (`cucumber-java`, `cucumber-junit-platform-engine`, `cucumber-picocontainer`)
- JUnit 5 Platform Suite (`junit-platform-suite`, `junit-jupiter`)

## Project structure
- `src/main/java/shop/Cart.java` — Shopping cart business logic
- `src/test/resources/features/cart.feature` — Gherkin feature specification (16 scenarios)
- `src/test/resources/junit-platform.properties` — Default Cucumber glue & report plugins
- `src/test/java/shop/steps/` — Step definitions (`CartSteps.java`), hooks (`Hooks.java`), and PicoContainer shared `World.java`
- `src/test/java/shop/runner/RunCucumberTest.java` — JUnit 5 Platform Suite runner
- `reports/cucumber-report.html` & `reports/cucumber-report.json` — Generated Cucumber reports

## Setup
1. Install JDK 17+ and Maven 3.8+.
2. Clone the repository.
3. From the project root, run the test suite:

```bash
mvn test
```

## Tag run commands
Run specific subsets using `-Dcucumber.filter.tags` (in PowerShell, wrap `-D...` in single quotes):

```powershell
# Run smoke tests
mvn test '-Dcucumber.filter.tags=@smoke'

# Run regression tests
mvn test '-Dcucumber.filter.tags=@regression'

# Run negative tests
mvn test '-Dcucumber.filter.tags=@negative'

# Exclude negative tests
mvn test '-Dcucumber.filter.tags=not @negative'
```

## Status log
- [x] 1A — Maven project + runner class created
- [x] 1B–1E — Core, shipping, and negative scenarios in `cart.feature`
- [x] 2A — Background + Scenario Outline (discount codes & $50 shipping boundary)
- [x] 2B — DataTable step (`adds these items`) using `asMaps()`
- [x] 2C — Custom `{money}` `@ParameterType`
- [x] 2D — `@Before`, `@After`, and `@AfterStep` failure logging hooks
- [x] 2E — Tags (`@smoke`, `@regression`, `@negative`) and `junit-platform.properties`
- [x] 2F — HTML and JSON reporting (`reports/cucumber-report.html`, `reports/cucumber-report.json`)
- [x] 2G — PicoContainer shared `World` class holding cart and caught exception

- [x] 1B–1E — Core, shipping, and negative scenarios in `cart.feature`
- [x] 2A — Background + Scenario Outline (discount codes & $50 shipping boundary)
- [x] 2B — DataTable step (`adds these items`) using `asMaps()`
- [x] 2C — Custom `{money}` `@ParameterType`
- [x] 2D — `@Before`, `@After`, and `@AfterStep` failure logging hooks
- [x] 2E — Tags (`@smoke`, `@regression`, `@negative`) and `junit-platform.properties`
- [x] 2F — HTML and JSON reporting (`reports/cucumber-report.html`, `reports/cucumber-report.json`)
- [x] 2G — PicoContainer shared `World` class holding cart and caught exception