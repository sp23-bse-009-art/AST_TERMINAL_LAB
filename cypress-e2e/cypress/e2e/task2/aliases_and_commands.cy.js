describe("Task 2 — Aliases & Custom Commands (SauceDemo)", () => {
  beforeEach(() => {
    cy.visit("/");
  });

  it("uses custom cy.login() command and aliases the sort dropdown to reorder products", () => {
    cy.login("standard_user", "secret_sauce");
    cy.url().should("include", "/inventory.html");

    cy.get('[data-test="product-sort-container"]').as("sortDropdown");
    cy.get("@sortDropdown").should("be.visible");
    cy.get("@sortDropdown").select("lohi");

    cy.get(".inventory_item_price").first().should("have.text", "$7.99");
  });
});
