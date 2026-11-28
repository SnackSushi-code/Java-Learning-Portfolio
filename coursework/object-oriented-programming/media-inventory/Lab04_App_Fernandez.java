/********************************************************
* Filename: Lab04_App_Fernandez
* Author: Nicholas Fernandez
* Created: 2/4/2026
* Modified: 2/7/2026
* Purpose: Manage a collection of object stored in an ArrayList. 
* Attributes:
*
* Methods: Arrays: 2D double array and 1D String array, Scanner,public , private, Strings, this. , if else statements, boolean , RemoveQuantity, ValidIDCode
*********************************************************/

import java.util.ArrayList;
import java.util.Scanner;

public class Lab04_App_Fernandez {
       
    public static void main (String[] args)
    {
        Lab04_App_Fernandez App = new Lab04_App_Fernandez();
        App.RunApp();
    }
 

    public void RunApp()
    {
        Scanner Media = new Scanner (System.in);
        ArrayList<Lab04_MediaItem_Fernandez> MediaList = new ArrayList<>();

        int choice = 0;

        while (choice != 6) {
            DisplayMenu();
            choice = Integer.parseInt(Media.nextLine());

            if (choice == 1) {
                addMediaItem(Media, MediaList);
            } 
            else if (choice == 2) {
                findMediaItemIndex(Media, MediaList);
            } 
            else if (choice == 3) {
                addQuantityToItem(Media, MediaList);
            } 
            else if (choice == 4) {
                removeQuantityFromItem(Media, MediaList);
            } 
            else if (choice == 5) {
                displayAllItems(MediaList);
            } 
            else if (choice == 6) {
                System.out.println("Goodbye");
            }
        }
    }

    public void DisplayMenu()
    {
        System.out.println("\n1) Add a media item");
        System.out.println("2) Find a media item by idCode");
        System.out.println("3) Add quantity to media item");
        System.out.println("4) Remove quantity from media item");
        System.out.println("5) Display all media items");
        System.out.println("6) Exit");
        System.out.print("Enter choice: ");
    }

    public void addMediaItem (Scanner Media, ArrayList<Lab04_MediaItem_Fernandez> MediaList)
    {
        System.out.print("Enter idCode (Format: M####): ");
        String ID = Media.nextLine();

        System.out.print("Enter title: ");
        String TITLE =Media.nextLine();

         Lab04_MediaItem_Fernandez item =  new Lab04_MediaItem_Fernandez (ID, TITLE);

         MediaList.add(item);
         System.out.println("Media item added.");
    }

    public int findMediaItemIndex(Scanner Media, ArrayList<Lab04_MediaItem_Fernandez> MediaList)
    {
        System.out.print("Enter idCode: ");
        String ID = Media.nextLine();

        for (int i = 0; i < MediaList.size(); i++)
        {
        if (MediaList.get(i).getIDcode().equals(ID))
        {
            System.out.println("Item found:");
            System.out.println(MediaList.get(i));
            return i;
        }
        }
            System.out.println("Media item not found.");
            return -1;
    }
    public void displayAllItems(ArrayList<Lab04_MediaItem_Fernandez> MediaList)
    {
        if (MediaList.isEmpty())
        {
            System.out.println("No media items.");
            return;
        }
        System.out.println("\n--- Media Items ---");
        for (Lab04_MediaItem_Fernandez item : MediaList)
        {
             System.out.println(item);
        }
    }

     public void addQuantityToItem(Scanner Media,ArrayList<Lab04_MediaItem_Fernandez> MediaList)
     {
        int index = findMediaItemIndex(Media, MediaList);
        if (index == -1) return;

        System.out.print("Enter quantity to add: ");
        int Amount = Integer.parseInt(Media.nextLine());

        if (MediaList.get(index).addQuantity(Amount))
        {
            System.out.println("Quantity updated.");
        }else {
            System.out.println("Invalid quantity.");
        }
     }

     public void removeQuantityFromItem(Scanner Media, ArrayList<Lab04_MediaItem_Fernandez> MediaList)
    {
        int index = findMediaItemIndex(Media, MediaList);
        if (index == -1) return;

        System.out.print("Enter quantity to remove: ");
        int Amount = Integer.parseInt(Media.nextLine());

        if (MediaList.get(index).removeQuantity(Amount)){
            System.out.println("Quantity updated.");
        } else {
            System.out.println("Invalid quantity.");
        }
    }

}
