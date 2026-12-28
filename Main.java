//Assignment 2
//Component 8: Main Class

/**
 * Main driver class (Components 8 & 9) instantiating Ecommerce, derived classes,
 * and additional helper classes while demonstrating control structures[cite: 1, 2].
 */
package ecommerce;
public class Main {

    public static void main(String[] args) {
        // Base class instance from Assignment 1 alongside derived class instances[cite: 1, 6, 9]
        Ecommerce baseItem = new Ecommerce(1, "Adibas", "Shoes", 100.00, 1.00, true, true);
        ElectronicsProduct laptop = new ElectronicsProduct(101, "ThinkBook 14", 2800.00, 1.45,
                true, "Lenowo", 24, true);
        ApparelProduct hoodie = new ApparelProduct(202, "Oversized Hoodie", 140.00, 0.45,
                false, true, "L", "Heavy Cotton", false);
        ApparelProduct clearanceTee = new ApparelProduct(203, "Graphic Tee", 60.00, 0.20,
                false, false, "M", "Cotton Jersey", true);

        // Manipulate attributes via setters (including negative input guard)
        hoodie.setPrice(-15.00);
        hoodie.setPrice(120.00);

        // Instantiate the three additional classes (Component 7)[cite: 1]
        ShoppingCart cart = new ShoppingCart("Aiman");
        cart.addItem(baseItem);
        cart.addItem(laptop);
        cart.addItem(hoodie);
        cart.addItem(clearanceTee);

        ShippingCalculator shippingCalc = new ShippingCalculator(3500.00);
        OrderReceiptGenerator receiptGen = new OrderReceiptGenerator("MSU Mart");

        // Loop + if/else to inspect items polymorphically (Components 3 & 9)[cite: 1, 2]
        System.out.println("=== PRODUCT INSPECTION ===");
        for (Ecommerce item : cart.getItems()) {
            item.displayDetails();
            if (item instanceof Discountable) {
                Discountable d = (Discountable) item;
                System.out.println("Discounted Price : RM "
                        + String.format("%.2f", d.applyPromotionalDiscount()));
            } else {
                System.out.println("Sale Price       : RM "
                        + String.format("%.2f", item.calculateSalePrice()));
            }
            System.out.println("Shipping Fee     : RM "
                    + String.format("%.2f", item.calculateShippingFee()) + "\n");
        }

        // Generate final order receipt
        receiptGen.printReceipt(cart, shippingCalc);
    }
}