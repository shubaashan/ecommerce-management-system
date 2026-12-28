//Assignment 2
//Component 7: Additional class 1 that manage customer's cart items
package ecommerce;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart{
    //Attribute
    private String customerName;
    private final List<Ecommerce> items;
    //Constructor
    public ShoppingCart(String customerName){
        this.customerName = (customerName != null && !customerName.trim().isEmpty())
            ? customerName : "Guest";
        this.items = new ArrayList<>();
    }
    //Getters
    public String getCustomerName(){
        return customerName;
    }

    public List<Ecommerce> getItems(){
        return items;
    }
    //Setters 
    public void setCustomerName(String customerName){
        if(customerName != null && !customerName.trim().isEmpty()){
            this.customerName = customerName;
        }
    }
    //Computed getter
    public int getItemCount(){
        return items.size();
    }
    //Collection method
    public void addItem(Ecommerce product){
        if(product != null){
            items.add(product);
        }
    }
    //Method to calculate total item cost after polymorphic discount
    public double calculateSubTotal(){
        double subtotal = 0.0;
        for(Ecommerce item : items){
            if(item instanceof Discountable){
                subtotal += ((Discountable) item).applyPromotionalDiscount();
            }else{
                subtotal += item.calculateSalePrice();
            }
        }
        return subtotal;
    }

    public double calculateTotalWeight(){
        double totalWeight = 0.0;
        for(Ecommerce item : items){
            totalWeight += item.getWeightKG();
        }
        return totalWeight;
    }
}