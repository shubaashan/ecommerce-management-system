//Assignment 2
//Component 7: Additional class 2 for calculating shipping fee across cart item and determining free-shipping eligibility
package ecommerce;
import java.util.List;

public class ShippingCalculator{
    //Attribute
    private double freeShippingThreshold;
    //Constructor
    public ShippingCalculator(double freeShippingThreshold){
        this.freeShippingThreshold = Math.max(0.0, freeShippingThreshold);
    }
    //Getter
    public double getFreeShippingThreshold(){
        return freeShippingThreshold;
    }
    //Setter
    public void setFreeShippingThreshold(double freeShippingThreshold){
        if(freeShippingThreshold >= 0.0){
            this.freeShippingThreshold = freeShippingThreshold;
        }
    }
    //Method to calculate shipping using a while loop, unless threshold is met than free shipping
    public double calculateOrderShipping(ShoppingCart cart, double discountedSubtotal){
        if(discountedSubtotal >= freeShippingThreshold){
            return 0.0;
        }

        double totalShipping = 0.0;
        int index = 0;
        List<Ecommerce> cartItems = cart.getItems();
        while (index < cartItems.size()){
            totalShipping += cartItems.get(index).calculateShippingFee();
            index++;
        }
        return totalShipping;
    }
}