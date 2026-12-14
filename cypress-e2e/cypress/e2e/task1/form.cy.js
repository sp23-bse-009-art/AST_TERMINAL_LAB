describe("Task 1 — Form Test (SauceDemo Checkout)", () => {
  it("Form Test 1: fills out the checkout form and asserts order confirmation", () => {
    cy.visit("/");
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();

    cy.get('[data-test="add-to-cart-sauce-labs-backpack"]').click();
    cy.get(".shopping_cart_link").click();
    cy.get('[data-test="checkout"]').click();

    cy.url().should("include", "/checkout-step-one.html");
    cy.get('[data-test="firstName"]').type("Ali");
    cy.get('[data-test="lastName"]').type("Khan");
    cy.get('[data-test="postalCode"]').type("54000");
    cy.get('[data-test="continue"]').click();

    cy.url().should("include", "/checkout-step-two.html");
    cy.get('[data-test="finish"]').click();

    cy.url().should("include", "/checkout-complete.html");
    cy.get('[data-test="complete-header"]')
      .should("be.visible")
      .and("have.text", "Thank you for your order!");
  });
});
