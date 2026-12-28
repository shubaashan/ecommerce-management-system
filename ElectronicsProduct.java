//Assignment 2
//Component 2: 1st Derived class extending Ecommerce for electronic products
package ecommerce;
public class ElectronicsProduct extends Ecommerce implements Discountable{
    //Attribute
    private String brand;
    private int warrantyMonths;
    private boolean fragile;
    //Constructor
    public ElectronicsProduct(int productID, String productName, double price, double weightKG, boolean onSale, String brand, int warrantyMonths, boolean fragile){
        super(productID, productName, "Electronics", price, weightKG, true, onSale);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
        this.fragile = fragile;
    }
    //Getters for child class attributes
    public String getBrand(){
        return brand;
    }

    public int getWarrantyMonths(){
        return warrantyMonths;
    }

    public boolean isFragile(){
        return fragile;
    }
    //Setters for child class attributes
    public void setBrand(String brand){
        if(brand != null && !brand.trim().isEmpty()){
            this.brand = brand.trim();
        }
    }

    public void setWarrantyMonths(int warrantyMonths){
        if(warrantyMonths >= 0){
            this.warrantyMonths = warrantyMonths;
            setWarranty(warrantyMonths > 0);
        }
    }

    public void setFragile(boolean fragile){
        this.fragile = fragile;
    }
    //Component 3: Polymorpic discount logic
    //Method 1: Electronic gets 12% discount or 5% discount for items >= RM 1000
    @Override
    public double getDiscountRate(){
        if(isOnSale()){
            return 12.0;
        }else if(getPrice() >= 1000.0){
            return 5.0;
        }
        return 0.0;
    }

    @Override
    public double applyPromotionalDiscount(){
        double rate = getDiscountRate();
        if(rate > 0.0){
            return getPrice() * (1.0 - (rate / 100.0));
        }
        return getPrice();
    }
    //Method 2: Fragile electronics incur an additional RM 8.00 for protective surcharge
    @Override
    public double calculateShippingFee(){
        double baseFee = super.calculateShippingFee();
        if(fragile){
            return baseFee + 8.00;
        }
        return baseFee;
    }
    //Method 3: Display final details
    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Brand       : " + brand);
        System.out.println("Warranty    : " + warrantyMonths + " months");
        System.out.println("Fragile Pack: " + (fragile? "Yes (+RM 8.00)" : "No"));
    }
}