/*********************************************************
* Filename: Book.java
* Author: Nicholas Fernandez
* Created: 2/13/2026
* Modified:2/15/2026
* Purpose: Extend the Book subclass to Procduct
* Attributes: Author
*
* Methods: public, double calcDiscountAmt(), String toString(), and the constructor Book(String code, String description, double Price, String Author)
*********************************************************/
public class Book extends Product{
    
    private String Author;

    public Book (String code, String description, double Price, String Author)
    {
        super(code, description, Price, 0.05);
        this.Author = Author;
    }

    public double calcDiscountAmt()
    {
        if (isonSale()) 
        {
            return getPrice() * getQuantity() * 0.08;
        }
            return 0;
    }

    public String toString()
    {
        return getDescription() + " by " + Author;
    }
}