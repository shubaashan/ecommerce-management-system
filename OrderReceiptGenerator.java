//Assignment 2
//Component 7: Additional class 3 for Receipt summary of ShoppingCart and ShippingCalculator
package ecommerce;
public class OrderReceiptGenerator{
    //Attribute
    private String storeName;
    //Constructor
    public OrderReceiptGenerator(String storeName){
        this.storeName = storeName;
    }
    //Getter
    public String getStoreName(){
        return storeName;
    }
    //Setter
    public void setStoreName(String storeName){
        this.storeName = storeName;
    }
    //Method for Receipt print
    public void printReceipt(ShoppingCart cart, ShippingCalculator shippingCalc){
        System.out.println("\n=====================================");
        System.out.println("        " + storeName + " ORDER RECEIPT");
        System.out.println("\n=====================================");
        System.out.println("Customer    : " + cart.getCustomerName());
        System.out.println("Item Count  : " + cart.getItemCount());
        System.out.println("Total Weight: " + String.format("%.2f", cart.calculateTotalWeight()) + " kg");
        System.out.println("---------------------------------------");

        int itemNumber = 1;
        for(Ecommerce item : cart.getItems()){
            double finalPrice;
            String discountLabel;

            if(item instanceof Discountable){
                Discountable d = (Discountable) item;
                finalPrice = d.applyPromotionalDiscount();
                discountLabel = d.getDiscountRate() > 0
                    ? " (" + String.format("%.0f", d.getDiscountRate()) + "% off)"
                    : " (No discount)";
            }else{
                finalPrice = item.calculateSalePrice();
                discountLabel = item.isOnSale() ? "(10% off)" : "";
            }
            System.out.println(itemNumber + ". " + item.getProductName() + " [" + item.getCategory() + "] -> RM"
                                + String.format("%.2f", finalPrice) + discountLabel);
            itemNumber++;
        }

        double subtotal = cart.calculateSubTotal();
        double shippingFee = shippingCalc.calculateOrderShipping(cart, subtotal);
        double grandTotal = subtotal + shippingFee;

        System.out.println("----------------------------------------");
        System.out.println("Subtotal    : RM" + String.format("%.2f", subtotal));
        if(shippingFee == 0.0){
            System.out.println("Free Shipping");
        }else{
            System.out.println("Shipping Fee: RM" + String.format("%.2f", shippingFee));
        }
        System.out.println("Grand Total : RM" + String.format("%.2f", grandTotal));
        System.out.println("========================================");
    }
}