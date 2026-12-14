describe("Task 2 — Assertions Practice (SauceDemo)", () => {
  beforeEach(() => {
    cy.visit("/");
  });

  it("Assertion 1 (be.visible): verifies the login logo is visible", () => {
    cy.get(".login_logo").should("be.visible");
  });

  it("Assertion 2 (have.attr): verifies the login button has type submit", () => {
    cy.get('[data-test="login-button"]').should("have.attr", "type", "submit");
  });

  it("Assertion 3 (have.text): logs in and verifies the Products page heading text", () => {
    cy.login("standard_user", "secret_sauce");
    cy.get(".title").should("have.text", "Products");
  });

  it("Negative Assertion (not.exist): verifies no error banner exists initially and cart badge disappears after removal", () => {
    cy.get('[data-test="error"]').should("not.exist");

    cy.login("standard_user", "secret_sauce");
    cy.get('[data-test="add-to-cart-sauce-labs-backpack"]').click();
    cy.get(".shopping_cart_badge").should("be.visible").and("have.text", "1");

    cy.get('[data-test="remove-sauce-labs-backpack"]').click();
    cy.get(".shopping_cart_badge").should("not.exist");
  });
});
