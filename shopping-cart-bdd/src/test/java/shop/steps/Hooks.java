package shop.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import shop.Cart;

public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void createFreshCart() {
        world.cart = new Cart();
        world.caughtException = null;
    }

    @After
    public void cleanUp() {
        world.cart = null;
        world.caughtException = null;
    }

    @AfterStep
    public void logFailureDetails(Scenario scenario) {
        if (scenario.isFailed()) {
            String cartState = (world.cart == null)
                    ? "cart is null"
                    : "subtotal=$" + world.cart.getSubtotal()
                            + ", discountedSubtotal=$" + world.cart.getDiscountedSubtotal();
            scenario.log("Scenario failed. Cart state at failure: " + cartState
                    + ", last caught error message: " + world.getCaughtErrorMessage());
        }
    }
}
