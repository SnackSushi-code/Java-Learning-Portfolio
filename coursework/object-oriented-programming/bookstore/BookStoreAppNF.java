/*********************************************************
* Filename: BookStore.java
* Author: Nicholas Fernandez
* Created: 2/8/2026
* Modified:
* Purpose: Tracks a small bookstore inventory using 2 classes
* Attributes:
*
* Methods: private, public, class, boolean, int, double, String, if else statments, this., Character, ? operator, return
*********************************************************/

import java.util.Scanner;

public class BookStoreAppNF
{
    public static void main(String[] args) {
        BookStoreAppNF app = new BookStoreAppNF();
        app.runApp();
    }

    public void runApp() {
        Scanner BookInv = new Scanner(System.in);

        System.out.print("Enter inventory size: ");
        int SIZE = Integer.parseInt(BookInv.nextLine());

        BookNF[] inventory = new BookNF[SIZE];

        int choice = 0;


        while (choice != 6) {
            System.out.println("\n1) Add a book");
            System.out.println("2) Find a book by ISBN");
            System.out.println("3) Edit a book");
            System.out.println("4) Display all books");
            System.out.println("5) Display out-of-stock books");
            System.out.println("6) Exit");
            System.out.print("Enter choice: ");

        choice = Integer.parseInt(BookInv.nextLine());

            if (choice == 1) {
                addBook(BookInv, inventory);
            } 
            else if (choice == 4) {
                displayBooks(inventory);
            } 
            else if (choice == 6) {
                System.out.println("Goodbye.");
            }
        }
    }

         public void addBook(Scanner BookInv, BookNF[] inventory)
         {
            int index = -1;

        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] == null) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Inventory is full.");
            return;
        }

        System.out.print("Enter ISBN: ");
        String isbn = BookInv.nextLine();

        System.out.print("Enter Title: ");
        String title = BookInv.nextLine();
        
        System.out.print("Enter Author: ");
        String author = BookInv.nextLine();

        inventory[index] = new BookNF(isbn, title, author);
        System.out.println("Book added.");
    }

        public void displayBooks(BookNF[] inventory) {
        System.out.println("\n--- Inventory ---");
        for (BookNF book : inventory) {
            if (book != null) {
                System.out.println(book);
            }
        }
    }

}