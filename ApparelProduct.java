package ecommerce;
public class ApparelProduct extends Ecommerce implements Discountable{
    //Attribute
    private String size;
    private String fabricMaterial;
    private boolean clearanceItem;
    //Constructor
    public ApparelProduct(int productID, String productName, double price, double weightKG, boolean warranty, boolean onSale, String size, String fabricMaterial, boolean clearanceItem){
        super(productID, productName, "Apparel", price, weightKG, warranty, onSale);
        this.size = size;
        this.fabricMaterial = fabricMaterial;
        this.clearanceItem = clearanceItem;
    }
    //Getters
    public String getSize(){
        return size;
    }

    public String getFabricMaterial(){
        return fabricMaterial;
    }

    public boolean isClearanceItem(){
        return clearanceItem;
    }
    //Setters
    public void setSize(String size){
        if(size != null && !size.trim().isEmpty()){
            this.size = size.trim().toUpperCase();
        }
    }

    public void setFabricMaterial(String fabricMaterial){
        if(fabricMaterial != null && !fabricMaterial.trim().isEmpty()){
            this.fabricMaterial = fabricMaterial.trim();
        }
    }

    public void setClearanceItem(boolean clearanceItem){
        this.clearanceItem = clearanceItem;
    }
    //Components 3: Polymorphic discount logic
    //Method 1: Clearance apparel gets 25% off while regular sale is 15% off
    @Override
    public double getDiscountRate(){
        if(clearanceItem){
            return 25.0;
        }else if(isOnSale()){
            return 15.0;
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
    //Method 2: Lightweight apparel (<=0.50 kg) gets flat RM 3.00 courier fee
    @Override
    public double calculateShippingFee(){
        if(getWeightKG() <= 0.50){
            return 3.00;
        }
        return super.calculateShippingFee();
    }
    //Method 3: Display Final Details
    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Size           : " + size);
        System.out.println("Material       : " + fabricMaterial);
        System.out.println("Clearance Item?: " + (clearanceItem? "Yes (25% off)" : "No"));
    }
}