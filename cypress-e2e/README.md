# Cypress E2E Test Suite (CSE482 Part B)

End-to-end UI tests for [SauceDemo](https://www.saucedemo.com) using Cypress.

## Setup
```bash
cd cypress-e2e
npm install
```

## Running Tests

### Headless (Terminal)
```bash
# Run all tests (Task 1 + Task 2)
npx cypress run

# Run Task 1 specs only
npx cypress run --spec "cypress/e2e/task1/**/*.cy.js"

# Run Task 2 specs only
npx cypress run --spec "cypress/e2e/task2/**/*.cy.js"
```

### Interactive (Cypress Test Runner)
```bash
npx cypress open
```

## Folder Structure
- `cypress/e2e/task1/` — Task 1 functional tests (`login.cy.js`, `navigation.cy.js`, `form.cy.js`)
- `cypress/e2e/task2/` — Task 2 tests covering:
  - `assertions.cy.js`: `beforeEach()` hook, `be.visible`, `have.attr`, `have.text`, and `not.exist` negative assertions
  - `aliases_and_commands.cy.js`: `cy.get(...).as(...)` alias usage and custom `cy.login()` command
- `cypress/support/commands.js` — Custom Cypress `login(username, password)` command

## Reflection (Task 2)
One challenge I encountered while building the Task 2 Cypress suite was repeating the same login steps and element selectors across multiple test cases, which made the specs verbose and harder to maintain. In addition, launching Cypress in the IDE terminal initially failed because the `ELECTRON_RUN_AS_NODE` environment variable caused the Electron binary to reject Cypress startup flags. I solved the code repetition by creating a reusable `cy.login()` custom command in `cypress/support/commands.js` and pairing it with a `beforeEach()` hook for `cy.visit("/")` and element aliases with `.as()`. For the environment issue, I cleared `ELECTRON_RUN_AS_NODE` before running `npx cypress run`, which allowed all 11 tests across Task 1 and Task 2 to execute and pass cleanly.
