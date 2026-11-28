/*********************************************************
* Filename: ProductStoreAppNF.java
* Author: Nicholas Fernandez
* Created: 2/13/2026
* Modified:2/15/2026
* Purpose: 
* Attributes:
*
* Methods: 
*********************************************************/
import java.util.ArrayList;
import java.util.Scanner;

public class ProductStoreAppNF 
{
    
    public  static void main(String[] args)
    {
        ProductStoreAppNF app = new ProductStoreAppNF();
        app.runApp();
    }

    public void runApp()
    {
       Scanner store = new Scanner(System.in);
       ArrayList<Product> inventory = new ArrayList<>();
       
       System.out.print("Enter number of products (1 - 10): ");
        int slots = store.nextInt();
        store.nextLine();

    if (slots < 1 || slots > 8) {
        System.out.println("Invalid number of products.");
        return;
    }
        prePutCodes(inventory);
        
        int choice;
        do
        {
            displayMenu();
            choice = store.nextInt();
            store.nextLine();
            handleChoice(choice, inventory, store); 
        } 
       
        while (choice != 8);
        if (choice == 8)
        {
            System.out.println("Exiting the program. Goodbye!");
            return; 
        }
        
        
    }

    public void displayMenu()
    {
        System.out.println("\n1) Look up product by code ");
        System.out.println("2) Add product to inventory");
        System.out.println("3) Increase Quantity");
        System.out.println("4) Decrease Quantity");
        System.out.println("5) Toggle on-sale status");
        System.out.println("6) Display all inventory");
        System.out.println("7) Display out-of-stock items");
        System.out.println("8) Exit");
        System.out.print("Please Enter your choice: ");
    }
    

    public void handleChoice(int choice, ArrayList<Product> inventory, Scanner store)
    {
        if (choice == 1)
        {
            lookUpProduct(inventory, store);
        }
        else if (choice == 2)
        {
            addProduct(inventory, store);
        }
        else if (choice == 3)
        {
            changeQuantity(inventory, store, true);
        }
        else if (choice == 4)
        {
            changeQuantity(inventory, store, false);
        }
        else if (choice == 5)
        {
            toggleSale(inventory,store);
        }
        else if (choice == 6)
        {
            printInventory(inventory);
        }
        else if (choice == 7)
        {
            printOutOFStock(inventory);
        }   
    }

    public void lookUpProduct(ArrayList<Product> inventory, Scanner store)
    {
        System.out.print("Enter product code: ");
        String code = store.nextLine();
        
        Product product = findProductByCode(code, inventory);
        if (product == null)
        {
            System.out.println("Product can not be found: " + code);
        }
        else
        {
            System.out.println("Code: " + product.getCode());
            System.out.println("Description: " + product.toString());
            System.out.println("Price: $" + product.getPrice());
            System.out.println("On Sale: " + product.isonSale());
            System.out.println("Discount: " + product.getDiscount());
            System.out.println("Quantity: " + product.getQuantity());
        }
    }

        public void addProduct(ArrayList<Product> inventory, Scanner store)
        {
            System.out.print("Enter product code: ");
            String code = store.nextLine();
            
            Product exists = findProductByCode(code, inventory);
            if (exists != null)
            {
                System.out.print("Enter quantity to add please:  ");
                int quantity = store.nextInt();
                if (quantity > 0)
                {
                    exists.setQuantity(exists.getQuantity() + quantity);
                    System.out.println("Quantity updated.");
                }
                return;
            }

            System.out.print("Please select product type: 1) Product, 2) Album, 3) Book, 4) Software ");
            int type = store.nextInt();
            store.nextLine();

            System.out.print("Enter description: ");
            String description = store.nextLine();

            System.out.print("Enter price: ");
            double Price = store.nextDouble();
            store.nextLine();

            Product product = null; 
            if (type == 1)
            {
                product = new Product (code, description, Price, 0.0);
            }
            else if (type == 2)
            {
                System.out.print("Enter Artist: ");
                product = new Album (code, description, Price, store.nextLine());
            }
            else if (type == 3)
            {
                System.out.print("Enter Author: ");
                product = new Book (code, description, Price, store.nextLine());
            }
            else if (type == 4)
            {
                System.out.print("Enter Version: ");
                product = new Software (code, description, Price, store.nextLine());
            }

            if (product != null)
            {
                inventory.add(product);
                System.out.println("Product added.");
            }
         }

         public void changeQuantity(ArrayList<Product> inventory, Scanner store, boolean increase) {
        System.out.print("Enter product code: ");
        String code = store.nextLine();

        Product product = findProductByCode(code, inventory);
        if (product == null) 
        {
            System.out.println("Product not found.");
            return;
        }

        System.out.print("Enter amount: ");
        int amt = store.nextInt();

        if (amt < 0) 
        {
            System.out.println("Invalid amount.");
            return;
        }

        int newQty = increase ? product.getQuantity() + amt : product.getQuantity() - amt;
        if (newQty < 0) 
        {
            System.out.println("Quantity cannot go below 0.");
            return;
        }

        product.setQuantity(newQty);
    }

    public void toggleSale(ArrayList<Product> inventory, Scanner store) {
        System.out.print("Enter product code: ");
        Product product = findProductByCode(store.nextLine(), inventory);
        if (product != null) 
        {
            product.toggleSaleStat();
        }
    }

    public void printInventory(ArrayList<Product> inventory) {
        System.out.printf("%-6s %-25s %8s %8s %8s %10s %10s %10s\n",
                "Code", "Description", "Price", "Sale", "Qty", "Cost", "Discount", "Total");

        Product maxPrice = null;
        Product maxTotal = null;
        double highestTotal = 0;

        for (Product product : inventory) 
        {
           double cost = product.getPrice() * product.getQuantity();
            double discount = product.calcDiscountAmt();
            double total = cost - discount;

           System.out.printf("%-6s %-25s %8.2f %8b %8d %10.2f %10.2f %10.2f\n",
                    product.getCode(), product.toString(), product.getPrice(), product.isonSale(),
                    product.getQuantity(), cost, discount, total);

                    if (maxPrice == null || product.getPrice() > maxPrice.getPrice()) {
                        maxPrice = product;
                    }
                    if (total > highestTotal) {
                        highestTotal = total;
                        maxTotal = product;
                    }
        }

        if (maxPrice != null) 
        {
            System.out.println("Highest priced product: " + maxPrice.toString() + " $" + maxPrice.getPrice());
        }
        if (maxTotal != null) 
        {
            System.out.println("Product with highest total value: " + maxTotal.getCode() + " $" + highestTotal);
        }     
    }

    public void printOutOFStock(ArrayList<Product> inventory) {
        System.out.println("Out of stock items:");
        for (Product product : inventory) {
            if (product.getQuantity() == 0) {
                System.out.println(product.getCode() + " " + product.toString());
            }
        }
    }

    public Product findProductByCode(String code, ArrayList<Product> inventory) {
        for (Product product : inventory) {
            if (product.getCode().equalsIgnoreCase(code)) {
                return product;
            }
        }
        return null;
    }

    public void prePutCodes(ArrayList<Product> inventory) {
        inventory.add(new Album("sgtp", "Sgt. Peppers", 14.99, "The Beatles"));
        inventory.add(new Book("bk01", "Java Basics", 39.50, "Deitel"));
        inventory.add(new Book("bk02", "Clean Code", 44.99, "Martin"));
        inventory.add(new Software("sw01", "Photo Editor", 24.95, "3.1"));
        inventory.add(new Software("sw02", "IDE Pro", 119.99, "2025.2"));
        inventory.add(new Product("p100", "Coffee Mug", 9.99, 0.0));
    }
}
 