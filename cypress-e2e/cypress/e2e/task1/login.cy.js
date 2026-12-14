describe("Task 1 — Login Tests (SauceDemo)", () => {
  it("Login Test 1: logs in with valid credentials and lands on the products page", () => {
    cy.visit("/");
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    cy.url().should("include", "/inventory.html");
    cy.get(".title").should("be.visible").and("have.text", "Products");
  });

  it("Login Test 2: shows an error message for an incorrect password", () => {
    cy.visit("/");
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("wrong_password");
    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain", "Username and password do not match any user in this service");
  });

  it("Login Test 3: shows a validation message when both fields are empty", () => {
    cy.visit("/");
    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="error"]')
      .should("be.visible")
      .and("contain", "Username is required");
  });
});
