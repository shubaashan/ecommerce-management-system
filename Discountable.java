//Assignment 2
//Component 3: Common interface defining a shared contract for promotional discounts
package ecommerce;
public interface Discountable{
      
    double getDiscountRate();

    double applyPromotionalDiscount();
}