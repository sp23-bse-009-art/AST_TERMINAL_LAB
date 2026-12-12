package shop;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Shopping cart for the COMSATS CSE482 BDD project.
 * Business rules come straight from the assignment's rule table:
 * - Catalogue: Pen $2, Notebook $5, Backpack $40, Headphones $60. Max 10 of any one item.
 * - Adding: quantity must be >= 1; adding an existing item increases its quantity; over 10 is an error.
 * - Discounts: SAVE10 = 10% off any subtotal. SAVE20 = 20% off only when subtotal >= $100. Any other code is invalid.
 * - Shipping: $5, free when the DISCOUNTED subtotal is >= $50.
 */
public class Cart {

    private static final int MAX_QUANTITY_PER_ITEM = 10;
    private static final double FREE_SHIPPING_THRESHOLD = 50.0;
    private static final double STANDARD_SHIPPING_COST = 5.0;

    private static final Map<String, Double> CATALOGUE = Map.of(
            "Pen", 2.0,
            "Notebook", 5.0,
            "Backpack", 40.0,
            "Headphones", 60.0
    );

    // Preserves insertion order, which is nice for things like printing a receipt later.
    private final Map<String, Integer> items = new LinkedHashMap<>();

    private String appliedDiscountCode = null;

    public Cart() {
    }

    public void add(String itemName, int quantity) {
        requireKnownItem(itemName);

        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }

        int currentQuantity = items.getOrDefault(itemName, 0);
        int newQuantity = currentQuantity + quantity;

        if (newQuantity > MAX_QUANTITY_PER_ITEM) {
            throw new IllegalArgumentException(
                    "Cannot have more than " + MAX_QUANTITY_PER_ITEM + " of \"" + itemName + "\" in the cart");
        }

        items.put(itemName, newQuantity);
    }

    public void remove(String itemName) {
        items.remove(itemName);
    }

    public int getQuantity(String itemName) {
        return items.getOrDefault(itemName, 0);
    }

    /** Subtotal before any discount code is applied. */
    public double getSubtotal() {
        double subtotal = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            double unitPrice = CATALOGUE.get(entry.getKey());
            subtotal += unitPrice * entry.getValue();
        }
        return subtotal;
    }

    /** Subtotal after the currently applied discount code (if any) is taken off. */
    public double getDiscountedSubtotal() {
        double subtotal = getSubtotal();
        double discountRate = currentDiscountRate(subtotal);
        return subtotal - (subtotal * discountRate);
    }

    public void applyDiscountCode(String code) {
        if (!"SAVE10".equals(code) && !"SAVE20".equals(code)) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.appliedDiscountCode = code;
    }

    public double getShippingCost() {
        return getDiscountedSubtotal() >= FREE_SHIPPING_THRESHOLD ? 0.0 : STANDARD_SHIPPING_COST;
    }

    // ---- helpers ----

    private double currentDiscountRate(double subtotal) {
        if (appliedDiscountCode == null) {
            return 0.0;
        }
        if (appliedDiscountCode.equals("SAVE10")) {
            return 0.10;
        }
        if (appliedDiscountCode.equals("SAVE20")) {
            return subtotal >= 100.0 ? 0.20 : 0.0;
        }
        return 0.0;
    }

    private void requireKnownItem(String itemName) {
        if (!CATALOGUE.containsKey(itemName)) {
            throw new IllegalArgumentException("Unknown item: \"" + itemName + "\"");
        }
    }
}
