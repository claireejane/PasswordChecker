/*******************************************************************************
 *  ProductApp.java
 *
 *  Claire Jane T00783917
 *  COMP 1231 Assignment 2
 *  A food product system using interfaces (i.e.locking) to demonstrate polymorphism
 *.
 *  This is the driver class for testing the food product system. It demonstrates
 *  creating products, locking/unlocking them, updating values, and finding the
 *  lowest priced products.
 *  Date: June 26, 2025
 ******************************************************************************/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
public class ProductApp {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        //Creates the product records, filling the array
        System.out.println("Creating 4 product records:");
        Product[] products = new Product[4];
        products[0] = new Product("password",Category.UNCLASSIFIED,"X001",0.0,"Unknown",true);
        products[1] = new Product("password",Category.MEAT,"A001",72.45,"Chicken",false);
        products[2] = new Product("password",Category.DAIRY,"B002",20.0,"Ice Cream",false);
        products[3] = new Product("password",Category.BAKERY,"C003",6.99,"Bread",false);
        for (Product product : products) {
            System.out.println(product.toString());
        }
        System.out.println();
	//Hardcoded output statements to match sample exhibit, taking user inputs same line
        System.out.print("Set up a password. The password is ");
        products[0].setPassword(scan.nextLine());
        System.out.println("A password has been set up.");
        System.out.println();
        System.out.println("First product record is: " + products[0].toString());
        System.out.println();
        System.out.print("Lock the first product record using ");
        String password = scan.nextLine();
        products[0].lock(password);
        System.out.println();
        System.out.println("Attempt to change the price of the first product record.");
        products[0].setPrice(100.00);
        System.out.println();
        System.out.print("Unlock the first product record using ");
        String notPassword = scan.nextLine();
        products[0].unlock(notPassword);
        System.out.println();
        System.out.print("Unlock the first product record using ");
        password = scan.nextLine();
        products[0].unlock(password);
        System.out.println();
        products[0].setPrice(6.99);
        products[0].setDescription("Milk");
        products[0].setCategory(Category.DAIRY);
        System.out.println("The first product record's description, price and category have been updated: ");
        System.out.println(products[0].toString());
        System.out.println();
        System.out.println("List of food products that have the lowest price");
        printLowestPriceProducts(products);
    }
    //Lowest product method section
    public static ArrayList<Product> printLowestPriceProducts(Product[] products) {
    // Handle empty/null cases
    if (products == null || products.length == 0) {
        return new ArrayList<>();
    }
    
    ArrayList<Product> lowestProducts = new ArrayList<>();
    double lowestPrice = Double.MAX_VALUE;
    
    // Find lowest price in single pass
    for (Product product : products) {
        if (product == null) continue;
        
        if (product.getPrice() < lowestPrice) {
            lowestPrice = product.getPrice();
            lowestProducts.clear();
            lowestProducts.add(product);
        } else if (product.getPrice() == lowestPrice) {
            lowestProducts.add(product);
        }
    }
    
    // Print the lowest price products
    for (Product product : lowestProducts) {
        System.out.println(product.toString());
    }
    
    return lowestProducts;
}
}