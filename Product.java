/*******************************************************************************
 *  Product.java
 *
 *  Claire Jane T00783917
 *  COMP 1231 Assignment 2
 *  This class implements PasswordLockable and Category, and represents a food product.
 *  It includes attributes such as product code, description, price, and category,
 *  and supports locking and comparison by price.
 *  Date: June 26, 2025
 ******************************************************************************/

import java.util.Comparator;
//Product class declaration 
public class Product implements PasswordLockable, Category, Comparable<Product> {
    private String password;
    private int category;
    private String productCode;
    private double price;
    private String description;
    private boolean productIsLocked = false;

    //Constructor for product 
    public Product(String password, int category, String productCode, double price, String description, boolean productIsLocked) {
        this.password = password;
        this.category = category;
        this.productCode = productCode;
        this.price = price;
        this.description = description;
        this.productIsLocked = productIsLocked;
    }
    //Getters and setters 
    public String getProductCode(){
        return productCode;
    }

    public void setProductCode(String productCode){
        if (!productIsLocked)
            this.productCode = productCode;
        else
            System.out.println("Record is locked! Product code cannot be updated");
    }
    public void setCategory(int category) {
        if (!productIsLocked) {
            this.category = category;
        } else {
            System.out.println("Record is locked! Category cannot be updated");
        }
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        if (!productIsLocked) {
            this.description = description;
        } else {
            System.out.println("Record is locked! Description cannot be updated");
        }
    }
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (!productIsLocked) {
            this.price = price;
        }else{
            System.out.println("Record is locked! Price cannot be updated");
        }
    }
    public String categoryToString(){
        switch (category){
            case 0:
                return "Unclassified";
            case 1:
                return "Meat";
            case 2:
                return "Dairy";
            case 3:
                return "Bakery";
            default:
                 return "Unknown";
        }
    }
    //Overwritten methods and getters/setters
    //Main toString method to list all info about a product
    @Override
    public String toString() {
        return String.format(
                "Product Code:%-6s    Description:%-9s    Price:%6.2f    Category:%s",
                getProductCode(), description, price, categoryToString()
        );
    }

    @Override
    public int getCategory() {
        return category;
    }
    @Override
    public void setPassword(String password) {

        this.password = password;
    }
    //compareTo method to determine price
    @Override
    public int compareTo(Product o) {
        if (this.price < o.price) {
            return -1;  // this product costs less
        } else if (this.price > o.price) {
            return 1;   // this product costs more
        } else {
            return 0;   // prices are equal
        }

    }
    @Override
    public void lock(String password){
        if(password.equals(this.password)){
            System.out.println("The product record is now locked.");
            productIsLocked = true;
        }else{
            System.out.println("The product record is still unlocked.");
        }
    }
    @Override
    public void unlock(String password){
        if(password.equals(this.password)){
            System.out.println("The product record is now unlocked.");
            productIsLocked = false;
        }else{
            System.out.println("The product record is still locked.");
        }
    }
    @Override
    public boolean isLocked(){
        if (productIsLocked)
            return true;
        else
            return false;
        }

    }