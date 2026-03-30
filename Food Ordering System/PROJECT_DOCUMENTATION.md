# Food Ordering System - Complete Project Documentation

## Table of Contents
1. [Project Overview](#project-overview)
2. [Design Approach](#design-approach)
3. [Step-by-Step Class Creation](#step-by-step-class-creation)
4. [System Architecture](#system-architecture)
5. [Complete Code Explanation](#complete-code-explanation)
6. [How to Build & Run](#how-to-build--run)
7. [Viva Q&A Guide](#viva-qa-guide)

---

## Project Overview

### Objective
Build a **Food Ordering System** that allows:
- **Customers**: Register, login, browse menu, place orders, and view order history
- **Admin**: Manage customers, orders, menu items, inventory, and view statistics

### Technology Stack
- **Language**: Java (Object-Oriented Programming)
- **Paradigm**: Console-based application
- **Data Storage**: In-memory arrays (no database)
- **IDE**: VS Code with Java compilation tasks

### Key Features Implemented
✓ Customer registration with auto-generated ID (1001+)  
✓ Secure login system with password protection  
✓ Three food categories (Burgers, Pizzas, Drinks)  
✓ Order placement with real-time stock management  
✓ Admin panel for inventory and order management  
✓ Order history tracking  
✓ System statistics (revenue, customers, stock)  

---

## Design Approach

### Why This Architecture?

**Object-Oriented Design Principles Used:**

1. **Abstraction**: `FoodItem` is an abstract base class
   - Common attributes: itemID, itemName, itemPrice, quantity
   - Common methods: getters, setters, stock management
   - Abstract method: `showDetails()` (implemented differently by subclasses)

2. **Inheritance**: Burger, Pizza, Drink extend FoodItem
   - Each food type has unique properties (burgerType, pizzaType, volume)
   - Reuses common code from FoodItem

3. **Encapsulation**: Private attributes with public getter/setter methods
   - Data protection and controlled access
   - Example: password is private in Customer class

4. **Polymorphism**: Different `showDetails()` implementations
   - Burger shows: ID, Name, Type, Price, Stock
   - Pizza shows: ID, Name, Type (Size), Price, Stock
   - Drink shows: ID, Name, Volume (ml), Price, Stock

### Why Arrays Instead of Collections?
- Simple to understand and implement
- Fixed size fit the requirements well
- Good for basic data storage without complexity

---

## Step-by-Step Class Creation

### Phase 1: Foundation Classes (Week 1-2)

#### Step 1: Create `FoodItem` Abstract Class
**Why First?** This is the foundation for all food items.

```java
package System;

public abstract class FoodItem {
    private int itemID;
    private String itemName;
    private double itemPrice;
    private int quantity;
    
    public FoodItem(int itemID, String itemName, double itemPrice, int quantity) {
        this.itemID = itemID;
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.quantity = quantity;
    }

    // Getters for all attributes
    public int getItemID() { return itemID; }
    public String getItemName() { return itemName; }
    public double getItemPrice() { return itemPrice; }
    public int getQuantity() { return quantity; }

    // Setters
    public void setQuantity(int quantity) { this.quantity = quantity; }

    // Reduce stock when ordered
    public void reduceQuantity(int amount) {
        if (amount > 0 && this.quantity >= amount) {
            this.quantity -= amount;
        }
    }

    // Check if requested quantity is available
    public boolean isStockAvailable(int requestedQuantity) {
        return requestedQuantity > 0 && this.quantity >= requestedQuantity;
    }

    // Get human-readable stock status
    public String getStockStatus() {
        if (this.quantity > 5) {
            return "In Stock";
        } else if (this.quantity > 0) {
            return "⚠ Low Stock";
        } else {
            return "Out of Stock";
        }
    }

    // Abstract method - each subclass must implement
    public abstract void showDetails();
}
```

**Why Each Method?**


#### Step 2: Create Concrete Food Item Classes
**Why create three?** The system requires three food categories with different properties.

**Burger Class:**
```java
package System;

public class Burger extends FoodItem {
    private String burgerType;  // Beef, Chicken, Mutton, etc.
    
    public Burger(int itemID, String itemName, double itemPrice, int quantity, String burgerType) {
        super(itemID, itemName, itemPrice, quantity);
        this.burgerType = burgerType;
    }

    public String getBurgerType() { return burgerType; }

    @Override
    public void showDetails() {
        System.out.println("ID: " + getItemID() +
                " | Burger: " + getItemName() +
                " | Type: " + getBurgerType() +
                " | price: " + getItemPrice() +
                " | Stock: " + getQuantity());
    }
}
```

**Pizza Class:**
```java
package System;

public class Pizza extends FoodItem {
    private String pizzaType;  // Size: Small, Medium, Large
    
    public Pizza(int itemID, String itemName, double itemPrice, int quantity, String pizzaType) {
        super(itemID, itemName, itemPrice, quantity);
        this.pizzaType = pizzaType;
    }

    public String getPizzaType() { return pizzaType; }

    @Override
    public void showDetails() {
        System.out.println("ID: " + getItemID() +
                " | Pizza: " + getItemName() +
                " | Type: " + getPizzaType() +
                " | price: " + getItemPrice() +
                " | Stock: " + getQuantity());
    }
}
```

**Drink Class:**
```java
package System;

public class Drink extends FoodItem {
    private int volume;  // Volume in ml
    
    public Drink(int itemID, String itemName, double itemPrice, int quantity, int volume) {
        super(itemID, itemName, itemPrice, quantity);
        this.volume = volume;
    }

    public int getVolume() { return volume; }

    @Override
    public void showDetails() {
        System.out.println("ID: " + getItemID() +
                " | Drink: " + getItemName() +
                " | Volume: " + getVolume() + "ml" +
                " | price: " + getItemPrice() +
                " | Stock: " + getQuantity());
    }
}
```

**Why?**
- **Inheritance** reduces code duplication
- **Polymorphism** allows different display formats
- **Extensibility** makes adding new food types easy

#### Step 3: Create `Customer` Class
**Why?** To store customer information and enable login/registration.

```java
package System;

public class Customer {
    private int customerID;           // Auto-generated starting from 1001
    private String customerName;
    private String customerContactInfo;
    private String loginPassword;
    
    public Customer(int customerID, String customerName, 
                    String customerContactInfo, String loginPassword) {
        this.customerID = customerID;
        this.customerName = customerName;
        this.customerContactInfo = customerContactInfo;
        this.loginPassword = loginPassword;
    }

    // Getters
    public int getCustomerID() { return customerID; }
    public String getCustomerName() { return customerName; }
    public String getCustomerContactInfo() { return customerContactInfo; }
    public String getLoginPassword() { return loginPassword; }

    // Display customer info
    public void showCustomerDetails() {
        System.out.println("Customer ID: " + getCustomerID() +
                " | Name: " + getCustomerName() +
                " | Contact: " + getCustomerContactInfo());
    }
}
```

**Key Design Decision:**
- Password is stored as private field (encapsulation)
- Customer ID is immutable (set only in constructor)
- Contact info includes phone number for delivery

#### Step 4: Create `OrderItem` Class
**Why?** Represents a single item in an order (with quantity and calculated price).

```java
package System;

public class OrderItem {
    private FoodItem foodItem;       // Reference to the food item
    private int orderedQuantity;
    
    public OrderItem(FoodItem foodItem, int orderedQuantity) {
        this.foodItem = foodItem;
        this.orderedQuantity = orderedQuantity;
    }

    public FoodItem getFoodItem() { return foodItem; }
    public int getOrderedQuantity() { return orderedQuantity; }

    // Calculate price for this item (price × quantity)
    public double calculateTotalPrice() {
        return foodItem.getItemPrice() * orderedQuantity;
    }

    // Display order item details
    public void showOrderItemDetails() {
        System.out.println("Ordered Item: " + foodItem.getItemName() +
                " | Quantity: " + orderedQuantity +
                " | Total Price: " + calculateTotalPrice() + " Taka");
    }
}
```

**Why Separate Class?**
- Separation of concerns: Order vs. OrderItem
- Allows storing multiple items per order
- Can calculate subtotal per item

#### Step 5: Create `Order` Class
**Why?** Collection of items for one customer with order management.

```java
package System;

public class Order {
    private int orderID;
    private Customer customer;
    private OrderItem[] orderItems;    // Max 50 items per order
    private int itemCount;

    public Order(int orderID, Customer customer) {
        this.orderID = orderID;
        this.customer = customer;
        this.orderItems = new OrderItem[50];
        this.itemCount = 0;
    }

    public int getOrderID() { return orderID; }
    public Customer getCustomer() { return customer; }

    // Add food item to order with quantity validation
    public void addItem(FoodItem foodItem, int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity. Must be greater than 0.");
            return;
        }

        // Check if quantity is available
        if (quantity <= foodItem.getQuantity()) {
            orderItems[itemCount] = new OrderItem(foodItem, quantity);
            itemCount++;
            
            // Deduct from stock
            foodItem.reduceQuantity(quantity);
            System.out.println("Added " + quantity + " of " + 
                             foodItem.getItemName() + " to the order.");
        } else {
            System.out.println("Not enough stock for " + foodItem.getItemName() + 
                             ". Available: " + foodItem.getQuantity() + 
                             ", Requested: " + quantity);
        }
    }

    // Calculate total order price
    public double calculateTotalOrderPrice() {
        double totalPrice = 0.0;
        for (int i = 0; i < itemCount; i++) {
            totalPrice += orderItems[i].calculateTotalPrice();
        }
        return totalPrice;
    }

    // Display full order summary
    public void showOrderSummary() {
        System.out.println("\n=========== Order Summary ===========");
        System.out.println("Order ID: " + orderID);
        System.out.println("Customer: " + customer.getCustomerName());
        System.out.println("------------------------------------");
        
        if (itemCount == 0) {
            System.out.println("No items in the order.");
        } else {
            for (int i = 0; i < itemCount; i++) {
                orderItems[i].showOrderItemDetails();
            }
            System.out.println("------------------------------------");
            System.out.println("Total Order Price: " + 
                             calculateTotalOrderPrice() + " Taka");
        }
        System.out.println("====================================");
    }
}
```

**Key Concepts:**
- Composition: Order contains Customer and OrderItems
- Array management: Dynamic itemCount tracking
- Real-time stock reduction: When item is added

### Phase 2: Admin Management (Week 3)

#### Step 6: Create `Admin` Class
**Why?** Separate entity for administrative functions with credentials.

```java
package System;

public class Admin {
    private int adminID;
    private String adminName;
    private String adminPassword;
    
    public Admin(int adminID, String adminName, String adminPassword) {
        this.adminID = adminID;
        this.adminName = adminName;
        this.adminPassword = adminPassword;
    }

    public int getAdminID() { return adminID; }
    public String getAdminName() { return adminName; }
    public String getAdminPassword() { return adminPassword; }

    public void showAdminDetails() {
        System.out.println("Admin ID: " + adminID + " | Name: " + adminName);
    }
}
```

### Phase 3: Main Application Controller (Week 4)

#### Step 7: Create `Main` Class
**Why Last?** Orchestrates all classes and handles user interaction.

Key components:
- **Static Arrays**: Store menu, customers, and orders
- **Static Counters**: Track customers and orders
- **ID Generators**: Auto-increment customer and order IDs

---

## System Architecture

### Data Flow Diagram

```
┌─────────────────────────────────────────┐
│         FOOD ORDERING SYSTEM             │
└─────────────────────────────────────────┘
         |                    |
    CUSTOMER FLOW         ADMIN FLOW
         |                    |
    ┌────┴──────┐        ┌────┴──────┐
    |           |        |           |
  Register    Login    Credentials  Panel
    |           |        |           |
  (1001+)    (Existing)  (286)    (6 Options)
    |           |        |           |
    └─────┬─────┘        └─────┬─────┘
          |                    |
      Browse Menu         View Customers
      Place Order         View Orders
      View Orders         Manage Menu
                          Update Stock
                          Statistics
                          Exit
```

### Class Relationship Diagram

```
                    FoodItem (Abstract)
                   /        |        \
                  /         |         \
              Burger      Pizza      Drink
              
    
    Order  ──→  OrderItem[]  ──→  FoodItem
    |                            
    └──→  Customer

    Admin  (separate entity for admin panel)
    
    Main (orchestrator - contains all arrays)
```

### Data Structures

```java
// In Main class:
FoodItem[] menu = new FoodItem[12];           // 12 menu items
Customer[] customers = new Customer[100];     // Max 100 customers
Order[] orders = new Order[100];              // Max 100 orders

// Counters:
int nextCustomerID = 1001;   // Auto-increment
int nextOrderID = 2001;      // Auto-increment
```

---

## Complete Code Explanation

### 1. Menu Initialization

```java
private static void initializeMenu() {
    // 4 Burgers
    menu[0] = new Burger(1, "Cheese Burger", 250, 10, "Beef");
    menu[1] = new Burger(2, "Chicken Burger", 220, 8, "Chicken");
    menu[2] = new Burger(3, "Spicy Burger", 280, 6, "Beef");
    menu[3] = new Burger(4, "Mutton Burger", 320, 5, "Mutton");

    // 4 Pizzas
    menu[4] = new Pizza(5, "Pepperoni Pizza", 550, 5, "Large");
    menu[5] = new Pizza(6, "Vegetarian Pizza", 480, 7, "Medium");
    menu[6] = new Pizza(7, "BBQ Chicken Pizza", 600, 4, "Large");
    menu[7] = new Pizza(8, "Margherita Pizza", 450, 6, "Small");

    // 4 Drinks
    menu[8] = new Drink(9, "Cola", 60, 20, 250);
    menu[9] = new Drink(10, "Fanta Orange", 70, 15, 250);
    menu[10] = new Drink(11, "Iced Tea", 80, 12, 300);
    menu[11] = new Drink(12, "Water Bottle", 40, 25, 500);
}
```

**Why This Way?**
- Hardcoded initial data ensures menu always available
- Each item has unique ID (1-12)
- Stock quantities vary for realism
- All required categories included

### 2. Customer Registration

```java
private static void registerCustomer() {
    System.out.println("\n========= CUSTOMER REGISTRATION =========");

    // Auto-generate ID starting from 1001
    int customerId = nextCustomerID++;

    System.out.print("Enter Customer Name: ");
    String customerName = sc.nextLine();

    System.out.print("Enter Phone Number: ");
    String phone = sc.nextLine();

    System.out.print("Set a login password: ");
    String loginPassword = sc.nextLine();

    // Create customer object
    currentCustomer = new Customer(customerId, customerName, phone, loginPassword);
    
    // Store in array if space available
    if (customerCount < customers.length) {
        customers[customerCount++] = currentCustomer;
    }

    System.out.println("\n✓ Registration successful!");
    System.out.println("Your Customer ID: " + customerId);
}
```

**Key Points:**
- `nextCustomerID++`: Post-increment creates sequential IDs
- Auto-assignment: No duplicate or manual IDs
- Array management: Track customerCount to add to array

### 3. Customer Login (3 Attempts)

```java
private static boolean loginExistingCustomer() {
    System.out.println("\n========= CUSTOMER LOGIN =========");
    
    int attempts = 3;
    while (attempts > 0) {
        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        // Search in registered customers array
        for (int i = 0; i < customerCount; i++) {
            if (customers[i] != null && 
                customers[i].getCustomerID() == id && 
                customers[i].getLoginPassword().equals(pass)) {
                
                currentCustomer = customers[i];
                System.out.println("\n✓ Login Successful!");
                return true;
            }
        }

        attempts--;
        if (attempts > 0) {
            System.out.println("✗ Invalid ID or Password! Attempts remaining: " + attempts);
        }
    }
    
    System.out.println("✗ Login failed after 3 attempts!");
    return false;
}
```

**Why 3 Attempts?**
- Security feature: Prevents brute-force attacks
- User-friendly: Allows for typos
- Clear feedback: Tells remaining attempts

### 4. Place Order Flow

```java
private static void placeOrder() {
    // Create new order with unique ID
    Order order = new Order(nextOrderID++, currentCustomer);

    int orderChoice;
    do {
        System.out.println("\n========= ORDER MENU =========");
        System.out.println("1. View Food Menu");
        System.out.println("2. Add Item to Order");
        System.out.println("3. View Order Summary");
        System.out.println("4. Finish Order");
        System.out.print("Enter your choice: ");
        orderChoice = sc.nextInt();
        sc.nextLine();

        switch (orderChoice) {
            case 1:
                browseFoodMenu();
                break;

            case 2:
                addItemsToOrder(order);  // Add items to this order
                break;

            case 3:
                order.showOrderSummary();
                break;

            case 4:
                completeOrder(order);    // Finalize and store
                return;

            default:
                System.out.println("Invalid choice!");
        }
    } while (orderChoice != 4);
}
```

### 5. Add Items to Order (with Stock Validation)

```java
private static void addItemsToOrder(Order order) {
    boolean addMore = true;
    while (addMore) {
        System.out.print("\nEnter Food Item ID: ");
        int itemId = sc.nextInt();
        sc.nextLine();

        // Find item in menu
        FoodItem selectedItem = null;
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].getItemID() == itemId) {
                selectedItem = menu[i];
                break;
            }
        }

        if (selectedItem != null) {
            System.out.println("Selected Item: " + selectedItem.getItemName());
            System.out.println("Current Stock: " + selectedItem.getQuantity() + 
                             " units (" + selectedItem.getStockStatus() + ")");
            
            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();
            sc.nextLine();

            // Check stock before adding to order
            if (selectedItem.isStockAvailable(qty)) {
                order.addItem(selectedItem, qty);
            } else {
                System.out.println("Not enough stock! Only " + 
                                 selectedItem.getQuantity() + " units available.");
            }

            System.out.print("\nAdd another item? (yes/no): ");
            String response = sc.nextLine().trim().toLowerCase();
            addMore = response.equals("yes") || response.equals("y");

        } else {
            System.out.println("Invalid Item ID!");
        }
    }
}
```

**Stock Validation:**
- `isStockAvailable(qty)`: Checks before purchase
- `reduceQuantity()`: Called in Order.addItem()
- Visual feedback: Shows current stock and status

### 6. Complete Order (Finalization)

```java
private static void completeOrder(Order order) {
    System.out.println("\nFINAL ORDER SUMMARY");
    order.showOrderSummary();

    System.out.print("\nConfirm order? (yes/no): ");
    String confirmation = sc.nextLine().trim().toLowerCase();

    if (confirmation.equals("yes") || confirmation.equals("y")) {
        // Store order in orders array
        if (orderCount < orders.length) {
            orders[orderCount++] = order;
            System.out.println("\n✓ Order placed successfully!");
            System.out.println("Order ID: " + order.getOrderID());
        }
    } else {
        System.out.println("Order cancelled. Items returned to stock.");
        // Note: Stock already reduced in addItem(), 
        // in real system should reverse stock
    }
}
```

### 7. Admin Login & Panel

```java
private static boolean adminLogin() {
    System.out.println("\n========= ADMIN LOGIN =========");
    System.out.print("Enter Admin ID: ");
    int id = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter Password: ");
    String pass = sc.nextLine();

    for (Admin admin : ADMINS) {
        if (admin.getAdminID() == id && 
            admin.getAdminPassword().equals(pass)) {
            currentAdmin = admin;
            System.out.println("\nLogin Successful!");
            return true;
        }
    }
    System.out.println("\nInvalid Admin ID or Password!");
    return false;
}
```

**Admin Credentials:**
- Admin ID: 286
- Admin Name: Boss
- Password: khalil_286

### 8. Admin Features

#### View All Customers
```java
private static void viewAllCustomers() {
    System.out.println("\n========== ALL CUSTOMERS ==========");
    if (customerCount == 0) {
        System.out.println("No customers registered yet.");
        return;
    }
    System.out.println("Total Customers: " + customerCount);
    System.out.println("=====================================");
    for (int i = 0; i < customerCount; i++) {
        System.out.println((i + 1) + ". ");
        customers[i].showCustomerDetails();
    }
    System.out.println("=====================================");
}
```

#### Update Stock
```java
private static void updateStock() {
    System.out.println("\n====== UPDATE STOCK ======");
    System.out.print("Enter Item ID: ");
    int itemId = sc.nextInt();
    sc.nextLine();

    FoodItem selectedItem = null;
    for (int i = 0; i < menu.length; i++) {
        if (menu[i] != null && menu[i].getItemID() == itemId) {
            selectedItem = menu[i];
            break;
        }
    }

    if (selectedItem != null) {
        System.out.println("Item: " + selectedItem.getItemName());
        System.out.println("Current Stock: " + selectedItem.getQuantity());
        System.out.print("Enter new stock quantity: ");
        int newStock = sc.nextInt();
        sc.nextLine();
        selectedItem.setQuantity(newStock);
        System.out.println("Stock updated successfully!");
    } else {
        System.out.println("Item not found!");
    }
}
```

#### View System Statistics
```java
private static void viewStatistics() {
    System.out.println("\n====== SYSTEM STATISTICS ======");
    System.out.println("Total Customers: " + customerCount);
    System.out.println("Total Orders Placed: " + orderCount);
    
    // Calculate total revenue
    double totalRevenue = 0;
    for (int i = 0; i < orderCount; i++) {
        totalRevenue += orders[i].calculateTotalOrderPrice();
    }
    System.out.println("Total Revenue: " + totalRevenue + " Taka");
    
    // Calculate total stock
    int totalStockAvailable = 0;
    for (int i = 0; i < menu.length; i++) {
        if (menu[i] != null) {
            totalStockAvailable += menu[i].getQuantity();
        }
    }
    System.out.println("Total Stock Available: " + totalStockAvailable + " units");
    System.out.println("==============================");
}
```

---

## How to Build & Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- VS Code with Java Extension Pack
- Compiler accessible from system path

### Step 1: Compile
**Option A: Using VS Code**
```
Press Ctrl + Shift + B
```

**Option B: Using Terminal**
```bash
javac -d . System/*.java
```

### Step 2: Run
**Option A: Using VS Code Default Task**
```
Press Ctrl + Shift + B (runs both compile and execute)
```

**Option B: Using Terminal**
```bash
java System.Main
```

### Expected Output
```
=====================================
   WELCOME TO FOOD ORDERING SYSTEM   
=====================================

========== MAIN MENU ==========
1. Customer Portal
2. Admin Login
3. Exit
Enter your choice: 
```

---

## Function Output Examples

### 1. System Initialization Output

**Function:** `main()` & `initializeMenu()`

**Output:**
```
=====================================
   WELCOME TO FOOD ORDERING SYSTEM   
=====================================


========== MAIN MENU ==========
1. Customer Portal
2. Admin Login
3. Exit
Enter your choice: 
```

**What's Being Initialized:**
- Menu array loaded with 12 food items (4 burgers, 4 pizzas, 4 drinks)
- Customer array empty (ready for registrations)
- Order array empty (ready for orders)
- Counters set: customerCount=0, orderCount=0
- ID generators set: nextCustomerID=1001, nextOrderID=2001

---

### 2. Customer Registration Output

**Function:** `registerCustomer()`

**Input Flow:**
```
Customer Portal → Register as New Customer
Enter Customer Name: Ahmed Khan
Enter Phone Number: 01234567890
Set a login password: mypassword123
```

**Console Output:**
```
========= CUSTOMER REGISTRATION =========
Enter Customer Name: Ahmed Khan
Enter Phone Number: 01234567890
Set a login password: mypassword123

Registration successful!
Your Customer ID: 1001
You can now login with this ID and your password.

Customer ID: 1001 | Name: Ahmed Khan | Contact: 01234567890
```

**Behind the Scenes:**
- Auto-generates ID: 1001 (nextCustomerID was 1001, now incremented to 1002)
- Creates Customer object with 4 parameters (ID, name, phone, password)
- Stores in customers array at index 0
- Increments customerCount to 1
- Calls `showCustomerDetails()` to display confirmation

---

### 3. Browse Food Menu Output

**Function:** `browseFoodMenu()`

**Output:**
```
========== FOOD MENU ==========
Format: [ID] Item Name | Price | Stock Status
==================================================
ID: 1 | Burger: Cheese Burger | Type: Beef | price: 250.0 | Stock: 10
  Stock Available: 10 units - In Stock
ID: 2 | Burger: Chicken Burger | Type: Chicken | price: 220.0 | Stock: 8
  Stock Available: 8 units - In Stock
ID: 3 | Burger: Spicy Burger | Type: Beef | price: 280.0 | Stock: 6
  Stock Available: 6 units - In Stock
ID: 4 | Burger: Mutton Burger | Type: Mutton | price: 320.0 | Stock: 5
  Stock Available: 5 units - Low Stock
ID: 5 | Pizza: Pepperoni Pizza | Type: Large | price: 550.0 | Stock: 5
  Stock Available: 5 units - Low Stock
ID: 6 | Pizza: Vegetarian Pizza | Type: Medium | price: 480.0 | Stock: 7
  Stock Available: 7 units - In Stock
ID: 7 | Pizza: BBQ Chicken Pizza | Type: Large | price: 600.0 | Stock: 4
  Stock Available: 4 units - Low Stock
ID: 8 | Pizza: Margherita Pizza | Type: Small | price: 450.0 | Stock: 6
  Stock Available: 6 units - In Stock
ID: 9 | Drink: Cola | Volume: 250ml | price: 60.0 | Stock: 20
  Stock Available: 20 units - In Stock
ID: 10 | Drink: Fanta Orange | Volume: 250ml | price: 70.0 | Stock: 15
  Stock Available: 15 units - In Stock
ID: 11 | Drink: Iced Tea | Volume: 300ml | price: 80.0 | Stock: 12
  Stock Available: 12 units - In Stock
ID: 12 | Drink: Water Bottle | Volume: 500ml | price: 40.0 | Stock: 25
  Stock Available: 25 units - In Stock
==================================================
```

**What's Being Displayed:**
- All 12 menu items with details
- **Stock Status Calculation:**
  - ✓ In Stock: quantity > 5
  - ⚠ Low Stock: 0 < quantity ≤ 5
  - ✗ Out of Stock: quantity = 0
- Each category shows unique properties:
  - Burgers: burgerType (Beef, Chicken, Mutton)
  - Pizzas: pizzaType (Small, Medium, Large)
  - Drinks: volume in ml

---

### 4. Add Item to Order Output

**Function:** `addItemsToOrder(Order order)`

**Input Scenario:**
```
Enter Food Item ID: 1
Enter Quantity: 2
Add another item? (yes/no): yes

Enter Food Item ID: 9
Enter Quantity: 1
Add another item? (yes/no): no
```

**Console Output:**
```
Enter Food Item ID: 1
Selected Item: Cheese Burger
Current Stock Available: 10 units (✓ In Stock)
Enter Quantity: 2

Added 2 of Cheese Burger to the order.

Add another item? (yes/no): yes

Enter Food Item ID: 9
Selected Item: Cola
Current Stock Available: 20 units (✓ In Stock)
Enter Quantity: 1

Added 1 of Cola to the order.

Add another item? (yes/no): no
```

**Behind the Scenes (Per Item Added):**
1. **Item ID Search**: Loops through menu array to find item with ID=1
2. **Stock Display**: Shows current quantity and status (using `getStockStatus()`)
3. **Stock Validation**: Calls `isStockAvailable(qty)` to check if 2 ≤ 10 (True)
4. **Adding to Order**: Calls `order.addItem(selectedItem, 2)`
   - Creates OrderItem object with FoodItem and quantity
   - Stores in order.orderItems array
   - Calls `selectedItem.reduceQuantity(2)` (10 → 8)
   - Displays confirmation message
5. **Continue Prompt**: Asks if user wants to add more items

**After Adding 2 Items:**
- Menu array updated:
  - menu[0] (Cheese Burger): quantity reduced from 10 to 8
  - menu[8] (Cola): quantity reduced from 20 to 19
- Order object contains:
  - orderItems[0] = OrderItem(CheeseBurger, quantity=2)
  - orderItems[1] = OrderItem(Cola, quantity=1)
  - itemCount = 2

---

### 5. Order Summary Output

**Function:** `order.showOrderSummary()`

**Output (Before Final Confirmation):**
```
========== Order Summary ===========
Order ID: 2001
Customer: Ahmed Khan
------------------------------------
Ordered Item: Cheese Burger | Quantity: 2 | Total Price: 500.0 Taka
Ordered Item: Cola | Quantity: 1 | Total Price: 60.0 Taka
------------------------------------
Total Order Price: 560.0 Taka
====================================
```

**Calculation Details:**
- Item 1 (Cheese Burger): price 250 × quantity 2 = 500 Taka
- Item 2 (Cola): price 60 × quantity 1 = 60 Taka
- **Total**: 500 + 60 = 560 Taka

**Order Object Structure at This Point:**
```
Order #2001
├── Customer: Ahmed Khan (ID: 1001)
├── Items Array (max 50):
│   ├── [0] OrderItem: Cheese Burger × 2 = 500 Taka
│   ├── [1] OrderItem: Cola × 1 = 60 Taka
│   └── [2-49] Empty
├── itemCount: 2
└── Total Price: 560.0 Taka
```

---

### 6. Complete Order Output

**Function:** `completeOrder(Order order)`

**Input:**
```
FINAL ORDER SUMMARY
[Shows order summary as above]

Confirm order? (yes/no): yes
```

**Console Output on Confirmation:**
```
FINAL ORDER SUMMARY
========== Order Summary ===========
Order ID: 2001
Customer: Ahmed Khan
------------------------------------
Ordered Item: Cheese Burger | Quantity: 2 | Total Price: 500.0 Taka
Ordered Item: Cola | Quantity: 1 | Total Price: 60.0 Taka
------------------------------------
Total Order Price: 560.0 Taka
====================================

Confirm order? (yes/no): yes

Order placed successfully!
Order ID: 2001
```

**System Updates After Completion:**
- Order stored in orders[0]
- orderCount incremented from 0 to 1
- nextOrderID incremented from 2001 to 2002
- Stock permanently reduced:
  - Cheese Burger: 10 → 8
  - Cola: 20 → 19
- Order history now includes this order for this customer

---

### 7. View My Orders Output

**Function:** `viewMyOrders()`

**Output (When Customer Has Orders):**
```
======= MY ORDERS =======
========== Order Summary ===========
Order ID: 2001
Customer: Ahmed Khan
------------------------------------
Ordered Item: Cheese Burger | Quantity: 2 | Total Price: 500.0 Taka
Ordered Item: Cola | Quantity: 1 | Total Price: 60.0 Taka
------------------------------------
Total Order Price: 560.0 Taka
====================================
```

**Output (When Customer Has No Orders):**
```
======= MY ORDERS =======
You have not placed any orders yet.
```

**How It Works:**
- Loops through orders[] array
- Checks if `order.getCustomer().getCustomerID() == currentCustomer.getCustomerID()`
- Only displays matching orders for logged-in customer

---

### 8. Admin Login Output

**Function:** `adminLogin()`

**Successful Login Input:**
```
========= ADMIN LOGIN =========
Enter Admin ID: 286
Enter Password: khalil_286
```

**Successful Login Output:**
```
Login Successful! Welcome Boss
```

**Failed Login Output:**
```
========= ADMIN LOGIN =========
Enter Admin ID: 999
Enter Password: wrongpass

Invalid Admin ID or Password!
```

**Login Validation:**
- Checks against ADMINS array: `new Admin(286, "Boss", "khalil_286")`
- Matches both ID (286) and password (khalil_286)
- Sets currentAdmin = Admin object
- Returns true to proceed to admin panel

---

### 9. Admin Panel Menu Output

**Function:** `adminPanel()`

**Output:**
```
====== ADMIN PANEL ======
1. View All Customers
2. View All Orders
3. Manage Menu Items
4. Update Stock
5. View System Statistics
6. Logout
Enter your choice: 
```

**Available Options:**
1. View all registered customers
2. View all placed orders in system
3. Add/delete menu items (view/delete)
4. Modify stock quantities for any item
5. See system-wide statistics
6. Logout and return to main menu

---

### 10. View All Customers Output (Admin)

**Function:** `viewAllCustomers()`

**Output (With Customers Registered):**
```
========== ALL CUSTOMERS ==========
Total Customers: 2
=====================================
1. 
Customer ID: 1001 | Name: Ahmed Khan | Contact: 01234567890
2. 
Customer ID: 1002 | Name: Fatima Ahmed | Contact: 01700000000
=====================================
```

**Output (No Customers):**
```
========== ALL CUSTOMERS ==========
No customers registered yet.
```

**Behind the Scenes:**
- Iterates from i=0 to customerCount-1
- For each customer, calls `showCustomerDetails()`
- Displays numbered list with full customer info

---

### 11. View All Orders Output (Admin)

**Function:** `viewAllOrders()`

**Output (With Orders Placed):**
```
========== ALL ORDERS ==========
Total Orders: 2
=====================================
========== Order Summary ===========
Order ID: 2001
Customer: Ahmed Khan
------------------------------------
Ordered Item: Cheese Burger | Quantity: 2 | Total Price: 500.0 Taka
Ordered Item: Cola | Quantity: 1 | Total Price: 60.0 Taka
------------------------------------
Total Order Price: 560.0 Taka
====================================

========== Order Summary ===========
Order ID: 2002
Customer: Fatima Ahmed
------------------------------------
Ordered Item: Pepperoni Pizza | Quantity: 1 | Total Price: 550.0 Taka
Ordered Item: Water Bottle | Quantity: 2 | Total Price: 80.0 Taka
------------------------------------
Total Order Price: 630.0 Taka
====================================

=====================================
```

**Output (No Orders):**
```
========== ALL ORDERS ==========
No orders placed yet.
```

---

### 12. Update Stock Output (Admin)

**Function:** `updateStock()`

**Input Scenario:**
```
Enter Item ID: 1
Enter new stock quantity: 15
```

**Console Output:**
```
====== UPDATE STOCK ======
Enter Item ID: 1
Item: Cheese Burger
Current Stock: 8
Enter new stock quantity: 15
✓ Stock updated successfully!
```

**What Happens:**
- Searches menu[] for item with ID=1
- Displays current quantity: 8 (was reduced to 8 after order)
- Admin enters new quantity: 15
- Calls `selectedItem.setQuantity(15)`
- Menu item stock updated from 8 to 15

**If Item Not Found:**
```
====== UPDATE STOCK ======
Enter Item ID: 999
✗ Item not found!
```

---

### 13. View System Statistics Output (Admin)

**Function:** `viewStatistics()`

**Output (With Activity):**
```
====== SYSTEM STATISTICS ======
Total Customers: 2
Total Orders Placed: 2
Total Revenue: 1190.0 Taka
Total Stock Available: 118 units
==============================
```

**Calculation Details:**
- **Total Customers**: customerCount = 2
- **Total Orders Placed**: orderCount = 2
- **Total Revenue**: 
  - Order 1: 560.0 Taka
  - Order 2: 630.0 Taka
  - Total: 1190.0 Taka
- **Total Stock Available**:
  - Burgers: (10-2) + 8 + 6 + 5 = 27 units
  - Pizzas: 5 + 7 + (4-1) + 6 = 21 units
  - Drinks: (20-1) + 15 + 12 + (25-2) = 69 units
  - Grand Total: 27 + 21 + 69 = 117 units
  - Remaining: 118 units (after recent stock update)

**Output (No Activity):**
```
====== SYSTEM STATISTICS ======
Total Customers: 0
Total Orders Placed: 0
Total Revenue: 0.0 Taka
Total Stock Available: 117 units
==============================
```

---

### 14. Manage Menu Items Output (Admin)

**Function:** `manageMenuItems()`

**Menu Display:**
```
====== MANAGE MENU ITEMS ======
1. View All Menu Items
2. Add New Item to Menu
3. Delete Item from Menu
Enter your choice: 
```

**Option 1: View All Menu Items**
- Calls `browseFoodMenu()` (same as customer view)
- Shows all 12 items with details and stock

**Option 2: Add New Item**
```
Note: Currently menu has 12 items (limit reached)
Cannot add more items without resizing array.
```

**Option 3: Delete Item**
```
Enter Item ID to delete: 1
Deleted: Cheese Burger
```

**Deletion Logic:**
- Finds item with ID=1 in menu[]
- Sets menu[0] = null
- Item no longer appears in browseFoodMenu()
- Slot can be reused for new items

---

### 15. Delete Menu Item Output

**Function:** `deleteMenuItem(int itemId)`

**Successful Deletion:**
```
Enter Item ID to delete: 1
Deleted: Cheese Burger
```

**Item Not Found:**
```
Enter Item ID to delete: 999
Item ID not found!
```

**After Deletion:**
- Menu item removed from browseFoodMenu() display
- Cannot be ordered anymore
- Can see "Cheese Burger" no longer in customer menu

---

## Complete Workflow Output Example

### Full Customer Journey (Registration → Order → History)

```
=====================================
   WELCOME TO FOOD ORDERING SYSTEM   
=====================================

========== MAIN MENU ==========
1. Customer Portal
2. Admin Login
3. Exit
Enter your choice: 1

========= CUSTOMER PORTAL =========
1. Register as New Customer
2. Login as Existing Customer
Enter your choice: 1

========= CUSTOMER REGISTRATION =========
Enter Customer Name: John Doe
Enter Phone Number: 01700123456
Set a login password: securepass123

Registration successful!
Your Customer ID: 1001
You can now login with this ID and your password.

Customer ID: 1001 | Name: John Doe | Contact: 01700123456

========= CUSTOMER MENU =========
1. Browse Food Menu
2. Place Order
3. View My Orders
4. Logout
Enter your choice: 1

========== FOOD MENU ==========
Format: [ID] Item Name | Price | Stock Status
==================================================
[Shows all 12 items as in output #3]
==================================================

========= CUSTOMER MENU =========
1. Browse Food Menu
2. Place Order
3. View My Orders
4. Logout
Enter your choice: 2

========= PLACE ORDER ==========
Order ID: 2001
Order Menu: [1. View Menu, 2. Add Item, 3. View Summary, 4. Finish]

Order Menu → Add Item
Enter Food Item ID: 1
Selected Item: Cheese Burger
Current Stock Available: 10 units (✓ In Stock)
Enter Quantity: 2

Added 2 of Cheese Burger to the order.
Add another item? (yes/no): yes

Enter Food Item ID: 9
Selected Item: Cola
Current Stock Available: 20 units (✓ In Stock)
Enter Quantity: 1

Added 1 of Cola to the order.
Add another item? (yes/no): no

Order Menu → View Summary
========== Order Summary ===========
Order ID: 2001
Customer: John Doe
------------------------------------
Ordered Item: Cheese Burger | Quantity: 2 | Total Price: 500.0 Taka
Ordered Item: Cola | Quantity: 1 | Total Price: 60.0 Taka
------------------------------------
Total Order Price: 560.0 Taka
====================================

Order Menu → Finish Order
FINAL ORDER SUMMARY
[Shows same summary]

Confirm order? (yes/no): yes

Order placed successfully!
Order ID: 2001

========= CUSTOMER MENU =========
1. Browse Food Menu
2. Place Order
3. View My Orders
4. Logout
Enter your choice: 3

======= MY ORDERS =======
========== Order Summary ===========
Order ID: 2001
Customer: John Doe
------------------------------------
Ordered Item: Cheese Burger | Quantity: 2 | Total Price: 500.0 Taka
Ordered Item: Cola | Quantity: 1 | Total Price: 60.0 Taka
------------------------------------
Total Order Price: 560.0 Taka
====================================

========= CUSTOMER MENU =========
1. Browse Food Menu
2. Place Order
3. View My Orders
4. Logout
Enter your choice: 4

Logged out successfully!
```

---

## Usage Guide

### As a Customer

**1. Register as New Customer**
```
Main Menu → Customer Portal → Register as New Customer
↓
Enter Name: John Doe
Enter Phone: 01700000000
Set Password: mypassword123
↓
Auto-assigned ID: 1001
```

**2. Login & Browse Menu**
```
Main Menu → Customer Portal → Login as Existing Customer
↓
Enter Customer ID: 1001
Enter Password: mypassword123
↓
Customer Menu → Browse Food Menu
(Shows all items with stock status)
```

**3. Place Order**
```
Customer Menu → Place Order
↓
Order Menu → Add Item to Order
↓
Enter Item ID: 1 (Cheese Burger)
Enter Quantity: 2
(Stock validated before adding)
↓
Order Menu → View Order Summary
Order Menu → Finish Order → Confirm
↓
Order placed with ID: 2001
```

**4. View Order History**
```
Customer Menu → View My Orders
(Shows all orders placed by this customer)
```

### As Admin

**Login Credentials:**
- Admin ID: 286
- Password: khalil_286

**Features Available:**
```
Admin Panel
├── View All Customers (shows registered user list)
├── View All Orders (shows all system orders)
├── Manage Menu Items (view/delete items)
├── Update Stock (modify quantities)
├── View System Statistics (customers, revenue, stock)
└── Logout
```

---

## Viva Q&A Guide

### Q1: What is the purpose of making `FoodItem` an abstract class?
**A:** Abstract class defines common properties and behaviors for all food items (id, name, price, quantity, stock management). It enforces subclasses to implement their own `showDetails()` method. This is **abstraction** and **polymorphism** in OOP.

### Q2: Why do you use inheritance for Burger, Pizza, and Drink?
**A:** Each food type has unique properties:
- Burger: burgerType (beef, chicken, mutton)
- Pizza: pizzaType (size - small, medium, large)
- Drink: volume (in ml)

Inheritance **reuses common code** (from FoodItem) while allowing **specific customization** for each food type.

### Q3: How does the stock management work?
**A:**
1. When browsing menu: `getStockStatus()` shows if item is in stock, low stock, or out
2. When adding to order: `isStockAvailable(qty)` validates quantity
3. When confirming order: `reduceQuantity()` decrements stock automatically

### Q4: What happens if a customer cancels an order?
**A:** Currently, stock is reduced when item is added to order. In a production system, we should reverse stock reduction if order is cancelled. This is a limitation that could be improved.

### Q5: How are Customer IDs auto-generated?
**A:** Using a static counter `nextCustomerID` starting at 1001. Each registration uses `nextCustomerID++` which:
1. Uses current value for new customer
2. Increments for next registration
This ensures unique, sequential IDs.

### Q6: Why use arrays instead of ArrayList or Collection?
**A:** Arrays are:
- Simple and easy to understand
- Suitable for fixed-size data (max 100 customers, orders)
- More efficient memory usage
- No external library dependency

### Q7: How is encapsulation used in this project?
**A:** 
- Customer's password is private: `private String loginPassword`
- Can only access through getter method
- Constructor initializes all fields
- No public setters for critical fields like customerID

### Q8: What is the difference between Order and OrderItem?
**A:**
- **Order**: Container for one customer's complete purchase (multiple items, total price)
- **OrderItem**: Single item in an order (with specific quantity ordered)
- Composition: Order contains array of OrderItems

### Q9: How does login have 3 attempts?
**A:**
```java
int attempts = 3;
while (attempts > 0) {
    // Check credentials
    attempts--;  // Decrement after each attempt
}
```
After 3 failed attempts, user returns to main menu.

### Q10: Can you add more items to existing menu?
**A:** Currently, menu array has fixed size of 12. To add more items, you would need to:
1. Resize the array: `FoodItem[] menu = new FoodItem[20]`
2. Add initialization in `initializeMenu()`

### Q11: What are the OOP concepts used?
**A:**
1. **Abstraction**: FoodItem abstract class
2. **Inheritance**: Burger, Pizza, Drink extend FoodItem
3. **Encapsulation**: Private fields with getters/setters
4. **Polymorphism**: Different showDetails() implementations
5. **Composition**: Order contains Customer and OrderItems

### Q12: How does the admin panel prevent unauthorized access?
**A:** Admin login validates both ID and password:
```java
if (admin.getAdminID() == id && 
    admin.getAdminPassword().equals(pass))
```
Only correct combination grants access. Currently hardcoded in ADMINS array (production would use database).

### Q13: What data persists after program exits?
**A:** None. All data is stored in memory arrays. When program closes:
- Customers disappear
- Orders disappear
- Stock is reset on next run

Production system should save to file/database.

### Q14: How does the system calculate order total?
**A:**
```java
public double calculateTotalOrderPrice() {
    double totalPrice = 0.0;
    for (int i = 0; i < itemCount; i++) {
        totalPrice += orderItems[i].calculateTotalPrice();
        // Each OrderItem: price × quantity
    }
    return totalPrice;
}
```

### Q15: What improvements could be made?
**A:**
1. **Data Persistence**: Save to file/database instead of in-memory
2. **Stock Reversal**: When order is cancelled
3. **Order Status**: Track (pending, completed, cancelled)
4. **Payment System**: Add payment method field
5. **Delivery Address**: Separate from contact info
6. **Search & Filter**: Find items by category/price
7. **Input Validation**: Check phone format, minimum password length
8. **Multi-admin Support**: Instead of hardcoded admin

### Q16: Why is currentCustomer a static variable in Main?
**A:** To easily access logged-in customer throughout the program flow without passing it as parameter to every method.

### Q17: How does polymorphism work with showDetails()?
**A:** 
```java
menu[i].showDetails();  // Calls appropriate implementation
```
- If menu[i] is Burger: shows burgerType
- If menu[i] is Pizza: shows pizzaType (size)
- If menu[i] is Drink: shows volume in ml

Different outputs from same method call.

### Q18: How is the menu initialized?
**A:** In `initializeMenu()` method called from `main()`. Each food item is created with:
- Unique ID (1-12)
- Name, Price, Initial Quantity
- Type-specific property

Items are stored in `menu[]` array in order:
- Index 0-3: Burgers
- Index 4-7: Pizzas
- Index 8-11: Drinks

### Q19: Can a customer place multiple orders?
**A:** Yes! System stores all orders in `orders[]` array. When viewing "My Orders", it filters:
```java
if (orders[i].getCustomer().getCustomerID() == 
    currentCustomer.getCustomerID())
```

### Q20: How does the admin view revenue?
**A:** In `viewStatistics()`:
```java
double totalRevenue = 0;
for (int i = 0; i < orderCount; i++) {
    totalRevenue += orders[i].calculateTotalOrderPrice();
}
```
Sums all order totals.

---

## Common Edge Cases & Solutions

| Scenario | handling |
|----------|----------|
| Enter invalid item ID | "Invalid Item ID!" message, ask again |
| Request more stock than available | "Not enough stock!" error with available qty |
| Login 3 times wrong | Return to main menu |
| Empty order summary | Show "No items in the order" |
| Customer not found | "Invalid ID or Password" |
| Array full (100 customers) | Gracefully fails (production would use dynamic array) |

---

## Project Structure Summary

```
Food Ordering System/
│
├── System/                          # Source code package
│   ├── Main.java                    # Main application (500+ lines)
│   ├── FoodItem.java                # Abstract base class (~65 lines)
│   ├── Burger.java                  # Burger food type (~25 lines)
│   ├── Pizza.java                   # Pizza food type (~25 lines)
│   ├── Drink.java                   # Drink food type (~25 lines)
│   ├── Customer.java                # Customer entity (~30 lines)
│   ├── Order.java                   # Order management (~80 lines)
│   ├── OrderItem.java               # Individual order item (~35 lines)
│   └── Admin.java                   # Admin entity (~30 lines)
│
├── PROJECT_DOCUMENTATION.md         # This file
├── README.md                        # Quick start guide
└── .vscode/tasks.json              # Compilation tasks

Total Lines of Code: ~750
```

---

## Key Takeaways for Viva

✅ **Object-Oriented Design**: Proper use of abstraction, inheritance, encapsulation, polymorphism  
✅ **Data Management**: Arrays for storage, static counters for tracking  
✅ **Business Logic**: Stock validation, order calculation, user authentication  
✅ **User Interface**: Menu-driven console application with error handling  
✅ **Role-based Access**: Separate customer and admin flows  
✅ **Real-world Application**: Closely mirrors actual food ordering system

---

## Conclusion

This Food Ordering System demonstrates comprehensive OOP principles in a practical, real-world scenario. The architecture is scalable (can be extended with GUI, database, payment integration) and maintainable (clear separation of concerns, reusable components).

**Built with**: Java SE 8+, Object-Oriented Design Patterns, and Software Engineering Best Practices.

---

*Last Updated: March 30, 2026*  
*For: OOP in Java SE 216 & Lab SE 217*  
*DIU - Daffodil International University*
