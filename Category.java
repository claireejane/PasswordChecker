/*******************************************************************************
 *  Category.java
 *
 *  Claire Jane T00783917
 *  COMP 1231 Assignment 2
 *  This interface defines constants and methods for food product categorization.
 *  Date: June 26, 2025
 ******************************************************************************/
//Defines category constants 
public interface Category {
     int UNCLASSIFIED = 0;
     int MEAT = 1;
     int DAIRY = 2;
     int BAKERY = 3;
//Defines abstract getters/setters to overwrite in Product class
    abstract int getCategory();
    abstract void setCategory(int category);


}
