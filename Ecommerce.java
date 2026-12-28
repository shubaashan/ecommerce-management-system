// Assignment 2
//Component 1: Base class representing an e-commerce product from Assignment 1
package ecommerce;
public class Ecommerce{
    //Component 1: Attributes
    private int productID;
    private String productName;
    private String category;
    private double price;
    private double weightKG;
    private boolean warranty;
    private boolean onSale;

    //Component 4: Default constructor
    public Ecommerce(){
        this.productID = 1;
        this.productName = "Adibas";
        this.category = "Shoes";
        this.price = 100.00;
        this.weightKG = 1.00;
        this.warranty = true;
        this.onSale = true;
    }

    //Component 4: Parameterized constructor
    public Ecommerce(int productID, String productName, String category, double price, double weightKG, boolean warranty, boolean onSale){
        this.productID = productID;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.weightKG = weightKG;
        this.warranty = warranty;
        this.onSale = onSale;
    }

    //Component 6: Getters method for retrieving attributes from the base class
    public int getProductID(){
        return productID;
    }
    public String getProductName(){
        return productName;
    }
    public String getCategory(){
        return category;
    }
    public double getPrice(){
        return price;
    }
    public double getWeightKG(){
        return weightKG;
    }
    //hasWarranty is suitable for boolean than getWarranty
    public boolean hasWarranty(){
        return warranty;
    }
    //isOnSale is suitable for boolean
    public boolean isOnSale(){
        return onSale;
    }

    //Component 5: Setters methods to facilitate attribute modification
    public void setProductID(int productID){
        if (productID > 0){
        this.productID = productID;
        }
    }
     //productName and category cannot be null and whitespace-only string
    public void setProductName(String productName){
        if(productName != null && !productName.trim().isEmpty()){
        this.productName = productName.trim();
        }
    }
    public void setCategory(String category){
        if(category != null && !category.trim().isEmpty()){
        this.category = category.trim();
        }
    }
    //Reject negative price and weight
    public void setPrice(double price){
        if(price >= 0.0){
            this.price = price;
        }else{
            System.out.println("Price is invalid");
        }
    }
    public void setWeightKG(double weightKG){
        if(weightKG >= 0.0){
            this.weightKG = weightKG;
        }else{
            System.out.println("Weight is invalid");
        }
    }
    public void setWarranty(boolean warranty){
        this.warranty = warranty;    
    }
    public void setOnSale(boolean onSale){
        this.onSale = onSale;
    }

    //Component 1: Method
    //Method 1: Calculate Shipping Based On weightKG (RM5.00 per kg)
    public double calculateShippingFee(){
        double ratePerKG = 5.00;
        return weightKG * ratePerKG;
    }

    //Method 2: Calculate 10% Discount Price if appliable
    public double calculateSalePrice(){
        double discountPercentage = 10.00;
        if (onSale){
            return price * (1.0 - (discountPercentage / 100.0));
        }
        return price;
    }

     //Method 3: Display Product Detail
    public void displayDetails(){
        System.out.println("---Product Detail---");
        System.out.println("Product ID            : " + productID);
        System.out.println("Product Name          : " + productName);
        System.out.println("Product Category      : " + category);
        System.out.println("Product Price         : RM " + String.format("%.2f", price)); //Price and weight formated to 2 d.p
        System.out.println("Product Weight        : " + String.format("%.2f", weightKG) + " kg");
        System.out.println("Product have Warranty?: " + (warranty ? "Yes" : "No"));
        System.out.println("Product is on Sale?   : " + (onSale ? "Yes" : "No"));
    }
}