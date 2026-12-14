describe("Task 1 — Navigation Tests (SauceDemo)", () => {
  beforeEach(() => {
    cy.visit("/");
    cy.get('[data-test="username"]').type("standard_user");
    cy.get('[data-test="password"]').type("secret_sauce");
    cy.get('[data-test="login-button"]').click();
    cy.url().should("include", "/inventory.html");
  });

  it("Navigation Test 1: clicks a product link and verifies the product details page", () => {
    cy.get(".inventory_item_name").first().click();

    cy.url().should("include", "/inventory-item.html");
    cy.get('[data-test="inventory-item-name"]')
      .should("be.visible")
      .and("have.text", "Sauce Labs Backpack");
  });

  it("Navigation Test 2: visits Products and Cart pages in sequence and verifies headings", () => {
    cy.get(".title").should("be.visible").and("have.text", "Products");

    cy.get(".shopping_cart_link").click();
    cy.url().should("include", "/cart.html");
    cy.get(".title").should("be.visible").and("have.text", "Your Cart");
  });
});
