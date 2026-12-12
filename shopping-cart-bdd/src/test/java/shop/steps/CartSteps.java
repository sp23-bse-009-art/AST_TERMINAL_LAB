package shop.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import shop.Cart;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    // Task 2C: custom parameter type. Matches "$40", "$0", "$12.50", etc.
    @ParameterType("\\$(\\d+(?:\\.\\d{1,2})?)")
    public Double money(String value) {
        return Double.parseDouble(value);
    }

    @Given("an empty cart")
    public void an_empty_cart() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @Given("a cart containing {int} {string}")
    public void a_cart_containing(int quantity, String itemName) {
        world.cart = new Cart();
        world.cart.add(itemName, quantity);
    }

    @When("the customer adds {int} {string} to the cart")
    public void the_customer_adds_to_the_cart(int quantity, String itemName) {
        world.cart.add(itemName, quantity);
    }

    @When("the customer removes {string} from the cart")
    public void the_customer_removes_from_the_cart(String itemName) {
        world.cart.remove(itemName);
    }

    @Given("a cart containing {int} \"Pen\", {int} \"Notebook\", {int} \"Backpack\" and {int} \"Headphones\"")
    public void a_cart_containing_a_mix_of_items(int pens, int notebooks, int backpacks, int headphones) {
        world.cart = new Cart();
        if (pens > 0) world.cart.add("Pen", pens);
        if (notebooks > 0) world.cart.add("Notebook", notebooks);
        if (backpacks > 0) world.cart.add("Backpack", backpacks);
        if (headphones > 0) world.cart.add("Headphones", headphones);
    }

    @When("the customer applies the code {string}")
    public void the_customer_applies_the_code(String code) {
        try {
            if (!"NONE".equals(code)) {
                world.cart.applyDiscountCode(code);
            }
            world.caughtException = null;
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @When("the customer adds these items:")
    public void the_customer_adds_these_items(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String itemName = row.get("item");
            int quantity = Integer.parseInt(row.get("quantity"));
            world.cart.add(itemName, quantity);
        }
    }

    @Then("the discounted subtotal should be ${int}")
    public void the_discounted_subtotal_should_be(int expectedDollars) {
        assertEquals(expectedDollars, world.cart.getDiscountedSubtotal(), 0.001);
    }

    @When("the customer tries to add {int} {string} to the cart")
    public void the_customer_tries_to_add_to_the_cart(int quantity, String itemName) {
        try {
            world.cart.add(itemName, quantity);
            world.caughtException = null;
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @Then("the cart should show the error {string}")
    public void the_cart_should_show_the_error(String expectedMessage) {
        if (expectedMessage.isEmpty()) {
            assertNull(world.caughtException);
        } else {
            assertEquals(expectedMessage, world.getCaughtErrorMessage());
        }
    }

    @Then("the cart should contain {int} {string}")
    public void the_cart_should_contain(int expectedQuantity, String itemName) {
        assertEquals(expectedQuantity, world.cart.getQuantity(itemName));
    }

    @Then("the cart should not contain {string}")
    public void the_cart_should_not_contain(String itemName) {
        assertEquals(0, world.cart.getQuantity(itemName));
    }

    @Then("the subtotal should be {money}")
    public void the_subtotal_should_be(Double expectedDollars) {
        assertEquals(expectedDollars, world.cart.getSubtotal(), 0.001);
    }

    @Then("shipping should cost {money}")
    public void shipping_should_cost(Double expectedDollars) {
        assertEquals(expectedDollars, world.cart.getShippingCost(), 0.001);
    }
}
