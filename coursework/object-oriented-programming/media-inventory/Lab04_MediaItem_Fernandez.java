/*********************************************************
* Filename: Lab04_MediaItem_Fernandez
* Author: Nicholas Fernandez
* Created: 2/4/2026
* Modified: 2/7/2026
* Purpose: Manage a collection of object stored in an ArrayList. 
* Attributes:
*
* Methods:  Arrays: 2D double array and 1D String array, Scanner,public , private, Strings, this. , if else statements, boolean , RemoveQuantity, ValidIDCode
*********************************************************/


public class Lab04_MediaItem_Fernandez {
    
    private String IDcode;
    private String TITLE;
    private int Quantity; 


    public Lab04_MediaItem_Fernandez (String IDcode, String TITLE)
    {
        if (ValidIDCode(IDcode))
        {
            this.IDcode = IDcode;
        }
        else
        {
            this.IDcode = "*";
        }

        this.TITLE = TITLE;
        this.Quantity = 0;
    }
    // private method that validates the ID Code
    private boolean ValidIDCode(String Code)
    {
        if (Code.length() != 5)
        {
            return false;
        }
        if (Code.charAt(0) != 'M')
        {
            return false;
        }
        for (int H = 1; H < 5; H++)
        {
            if (!Character.isDigit(Code.charAt(H)))
            {
                return false;
            }
        }
        return true;
    }

    public String getIDcode()
    {
        return IDcode;
    }

    public String getTITLE()
    {
        return TITLE;
    }

    public int getQuantity()
    {
        return Quantity;
    }

    public boolean addQuantity(int amount) {
        if (amount > 0) {
            Quantity += amount;
            return true;
        }
        return false;
    }
   
    public  boolean removeQuantity(int Amount)
    {
        if (Amount > 0 && Quantity - Amount >= 0)
        {
            Quantity -= Amount;
            return true;
        }
        return false;
    }

    public String toString ()
    {
        String Status;

        if (Quantity == 0)
        {
            Status = "Out of Stock";
        }
        else 
        {
            Status = "Available";
        }

        return IDcode + ": " + TITLE + "| QTY: " + Quantity + " | " + Status;
    }

}
