# 🛒 ProductApp

Java project for **Assignment 2** — demonstrating **interfaces, inheritance, comparables, and encapsulation**.  
This program models products with categories, prices, and descriptions while also implementing password protection and comparison features.  

---

## ✨ Features
- **Product class**:
  - Fields: product code, description, category, price, lock state, password
  - Methods to get/set product data
  - Password-based locking (`lock`, `unlock`, `isLocked`)
  - Implements `Comparable` for sorting by product code
  - Implements `PasswordLockable` for locking/unlocking
- **Category interface**:
  - Constants: `UNCLASSIFIED`, `MEAT`, `DAIRY`, `BAKERY`
  - Methods: `setCategory(int)`, `getCategory()`
- **PasswordLockable interface**:
  - Methods: `setPassword(String)`, `lock(String)`, `unlock(String)`, `isLocked()`
- **Comparable interface**:
  - `compareTo(Product)` allows products to be sorted and compared
- **Driver class (`ProductApp`)**:
  - Demonstrates creating and manipulating `Product` objects
  - Tests categories, price setting, product comparison, and locking functionality

---

## 🚀 How to Run
1. Compile all classes:
   ```bash
   javac *.java
2. Run the driver:
   java ProductApp
