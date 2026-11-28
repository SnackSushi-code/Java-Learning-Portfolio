/*********************************************************
* Filename: BookFernandez.java
* Author: Nicholas Fernandez
* Created: 2/8/2026
* Modified:
* Purpose: Tracks a small bookstore inventory using 2 classes
* Attributes:
*
* Methods: private, public, class, boolean, int, double, String, if else statments, this., Character, ? operator, return
*********************************************************/
public class BookNF {

    private String isbn;
    private String title;
    private String author;
    private int quantity;
    private double unitPrice;
    private boolean isNEW;
    private boolean onSale;


    public BookNF(String isbn, String title, String author) {
        if (isVALIDISBN(isbn)) {
            this.isbn = isbn;
        } else {
            this.isbn = "*";
        }

        this.title = title;
        this.author = author;
        this.quantity = 0;
        this.unitPrice = 0.0;
        this.isNEW = true;
        this.onSale = false;
    }

    public boolean isVALIDISBN(String isbn)
    {
        if (isbn.length() != 13)
        {
            return false;
        }
        if (!isbn.startsWith("978") && !isbn.startsWith("979")) {
            return false;
        }

        for (int i = 0; i < isbn.length(); i++) {
            if (!Character.isDigit(isbn.charAt(i))) {
                return false;
            }
        }

        return true;
    }
    
    //the getters
    public String getISBN()
    {
        return isbn;
    }

    public int getQUALITY()
    {
        return quantity;
    }


    //setters for the fields 
    public void setUnitPRICE(double price)
    {
        if (price >= 0)
        {
            unitPrice = price;
        }
    }

    public void setNEW(boolean value)
    {
        isNEW = value;
    }

    public void setOnSale(boolean value)
    {
        onSale = value; 
    }

    public boolean addQuantity(int amount)
    {
        if (amount > 0) {
            quantity += amount;
            return true;
        }
        return false;
    }


    public boolean deductQuantity(int amount) {
        if (amount > 0 && quantity - amount >= 0) {
            quantity -= amount;
            return true;
        }
        return false;
    }

  // the "?" is a conditional operator that is like an if else statement
    public String toString() {
        String condition = isNEW ?  "New" : "Used";
        String sale = onSale ? "On sale" : "Not on sale";

        return "Qty: " + quantity + " | " + isbn + ": " +
               title + " - " + author + " - " +
               condition + " - $" +
               String.format("%.2f", unitPrice) +
               " (" + sale + ")";

            }
}
