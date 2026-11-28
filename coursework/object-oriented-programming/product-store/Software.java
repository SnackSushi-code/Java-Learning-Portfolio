/*********************************************************
* Filename: Software.java
* Author: Nicholas Fernandez
* Created: 2/13/2026
* Modified:2/15/2026
* Purpose: Extend the Software subclass to Product
* Attributes: Version
*
* Methods: public, double calcDiscountAmt(), String toString(), and the constructor Software(String code, String description, double Price, String Version)
*********************************************************/
public class Software extends Product {
    
    private String Version;

    public Software (String code, String description, double Price, String Version)
    {
        super(code, description, Price, 0.12);
        this.Version = Version;
    }

    public double calcDiscountAmt()
    {
        if (isonSale()) {
            return getPrice() * getQuantity() * 0.20;
    }
    return 0;
    }

    public String toString()
    {
        return getDescription() + " v" + Version;
    }
}