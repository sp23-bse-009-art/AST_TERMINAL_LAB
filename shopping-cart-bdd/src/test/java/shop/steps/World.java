package shop.steps;

import shop.Cart;

/**
 * Shared scenario state injected by cucumber-picocontainer into step and hook classes.
 */
public class World {

    public Cart cart;
    public Exception caughtException;

    public String getCaughtErrorMessage() {
        return caughtException == null ? null : caughtException.getMessage();
    }
}
