/*********************************************************
* Filename: Album.java
* Author: Nicholas Fernandez
* Created: 2/13/2026
* Modified:2/15/2026
* Purpose: Extend the Album subclass to Product
* Attributes: Artist
*
* Methods: public, double calcDiscountAmt(), String toString(), and the constructor Album(String code, String description, double Price, String Artist)
*********************************************************/
public class Album extends Product {
    private String Artist;

    public  Album(String code, String description, double Price, String Artist)
    {
        super(code, description, Price, 0.10);
        this.Artist = Artist;
    }

    public double calcDiscountAmt()
    {
        if (isonSale())
        {
            return getPrice() * getQuantity() * 0.15;
        }
        return 0;
    }

    public String toString()
    {
        return getDescription() + "(" + Artist + ")";
    }
}
