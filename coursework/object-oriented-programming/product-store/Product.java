/*********************************************************
* Filename: Product.java
* Author: Nicholas Fernandez
* Created: 2/13/2026
* Modified:2/15/2026
* Purpose: Parent Class takes all of the subclasses to present as products for the app
* Attributes:code, description, onSale, Price, quantity, and discount
*
* Methods: public, String getCode(), String getDescription(), boolean isonSale(), double getPrice(), int getQuantity(), double getDiscount(), void setQuantity(int quantity), void toggleSaleStat(), double calcDiscountAmt(), and String toString()
*********************************************************/

public class Product {
    private String code;
    private String description;
    private boolean onSale;
    private double Price; 
    private int quantity; 
    private double discount;

    public Product (String code, String description,double Price, double discount)
    {
        this.code = code;
        this.description = description;
        this.Price = Price;
        this.discount = discount;
        this.onSale = false;
        this.quantity = 0;
    }

    public String getCode()
    {
        return code; 
    }

    public String getDescription()
    {
        return description;
    }

    public boolean isonSale()
    {
        return onSale;
    }

    public double getPrice()
    {
        return Price;
    }
    
    public int getQuantity()
    {
        return quantity;
    }

    public double getDiscount()
    {
        return discount;
    }

    public void setQuantity (int quantity)
    {
        if (quantity >= 0)
        {
            this.quantity = quantity;
        }
    }

    public void toggleSaleStat()
    {
        onSale = !onSale;
    }

    public double calcDiscountAmt()
    {
        if(onSale)
        {
            return Price * quantity * discount;
        }
        return 0;
    }

    public String toString()
    {
        return description;
    }
}
