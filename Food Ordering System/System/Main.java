package System;

import java.util.Scanner; // For console input


//Driver class to run the food ordering system with console-based interaction.
public class Main {
    private static FoodItem[] menu = new FoodItem[12]; // Fixed size menu array with 12 items
    private static Scanner sc = new Scanner(System.in);
    private static Customer currentCustomer = null;  // To track the currently logged-in customer
    private static Admin currentAdmin = null;  // To track the Admin user when logged in
    private static Customer[] customers = new Customer[100]; // Array to store registered customers
    private static Order[] orders = new Order[100]; // Array to store placed orders
    private static int customerCount = 0; // Counter to track number of registered customers
    private static int orderCount = 0; // Counter to track number of placed orders
    private static int nextCustomerID = 1001; // Auto-incrementing customer ID generator
    private static int nextOrderID = 2001; // Auto-incrementing order ID generator
    
    // Default admin credentials 
    // Admin array with default admin credentials
    private static final Admin[] ADMINS = {
        new Admin(286, "Boss", "khalil_286")
    };


    // Main method to start the application system
    public static void main(String[] args) {
        initializeMenu(); // Load initial menu items

        System.out.println("=====================================");
        System.out.println("   WELCOME TO FOOD ORDERING SYSTEM   ");
        System.out.println("=====================================\n");

        // Login choice screen (Nested loops for main menu and customer/admin sub-menus)
        int loginChoice;
        do {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Customer Portal");
            System.out.println("2. Admin Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            loginChoice = sc.nextInt();
            sc.nextLine();

            switch (loginChoice) {
                case 1:
                    customerFlow();
                    break;

                case 2:
                    if (adminLogin()) {
                        adminPanel();
                    }
                    break;

                case 3:
                    System.out.println("\nThank you for using Food Ordering System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (true);
    }
    

    // Customer portal flow with registration/login and customer menu
    private static void customerFlow() {
        // Customer Registration or Login choice
        System.out.println("\n========= CUSTOMER PORTAL =========");
        System.out.println("1. Register as New Customer");
        System.out.println("2. Login as Existing Customer");
        System.out.print("Enter your choice: ");
        int customerChoice = sc.nextInt();
        sc.nextLine();

        switch (customerChoice) {
            case 1:
                registerCustomer(); 
                break;

            case 2:
                if (!loginExistingCustomer()) {
                    System.out.println("Login failed. Returning to main menu...");
                    return;
                }
                break;

            default:
                System.out.println("Invalid choice!");
                return;
        }

        int choice;
        do {
            System.out.println("\n========= CUSTOMER MENU =========");
            System.out.println("1. Browse Food Menu");
            System.out.println("2. Place Order");
            System.out.println("3. View My Orders");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    browseFoodMenu();
                    break;

                case 2:
                    placeOrder();
                    break;

                case 3:
                    viewMyOrders();
                    break;

                case 4:
                    System.out.println("Logged out successfully!");
                    currentCustomer = null;
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);
    }
      

    // Admin login method to authenticate admin users
    private static boolean adminLogin() {
        System.out.println("\n========= ADMIN LOGIN =========");
        System.out.print("Enter Admin ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        for (Admin admin : ADMINS) {
            if (admin.getAdminID() == id && admin.getAdminPassword().equals(pass)) {
                currentAdmin = admin;
                System.out.println("\nLogin Successful! Welcome " + currentAdmin.getAdminName());
                return true;
            }
        }
        System.out.println("\nInvalid Admin ID or Password!");
        return false;
    }
    

    // Admin panel with options to manage customers, orders, menu items, and view statistics
    private static void adminPanel() {
        int choice;
        do {
            System.out.println("\n====== ADMIN PANEL ======");
            System.out.println("1. View All Customers");
            System.out.println("2. View All Orders");
            System.out.println("3. Manage Menu Items");
            System.out.println("4. Update Stock");
            System.out.println("5. View System Statistics");
            System.out.println("6. Logout");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    viewAllCustomers();
                    break;

                case 2:
                    viewAllOrders();
                    break;

                case 3:
                    manageMenuItems();
                    break;

                case 4:
                    updateStock();
                    break;

                case 5:
                    viewStatistics();
                    break;

                case 6:
                    System.out.println("\nAdmin logged out successfully!");
                    currentAdmin = null;
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }
    

    // Method to view all registered customers with details(Admin Functionality)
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
    

    // Method to view all placed orders with summaries(Admin Functionality)
    private static void viewAllOrders() {
        System.out.println("\n========== ALL ORDERS ==========");
        if (orderCount == 0) {
            System.out.println("No orders placed yet.");
            return;
        }
        System.out.println("Total Orders: " + orderCount);
        System.out.println("=====================================");
        for (int i = 0; i < orderCount; i++) {
            orders[i].showOrderSummary();
        }
        System.out.println("=====================================");
    }
    

    // Method to manage menu items (Admin Functionality)
    private static void manageMenuItems() {
        System.out.println("\n====== MANAGE MENU ITEMS ======");
        System.out.println("1. View All Menu Items");
        System.out.println("2. Add New Item to Menu");
        System.out.println("3. Delete Item from Menu");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                browseFoodMenu();
                break;

            case 2:
                System.out.println("Note: Currently menu has " + menu.length + " items (limit reached)");
                System.out.println("Cannot add more items without resizing array.");
                break;

            case 3:
                System.out.print("Enter Item ID to delete: ");
                int itemId = sc.nextInt();
                sc.nextLine();
                deleteMenuItem(itemId);
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }
    
    // Method to delete a menu item by ID (Admin Functionality)
    private static void deleteMenuItem(int itemId) {
        for (int i = 0; i < menu.length; i++) {
            if (menu[i] != null && menu[i].getItemID() == itemId) {
                System.out.println("Deleted: " + menu[i].getItemName());
                menu[i] = null;
                return;
            }
        }
        System.out.println("Item ID not found!");
    }
    

    // Method to update stock quantity of a menu item (Admin Functionality)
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
    

    // Method to view system statistics like total customers, orders, revenue, and stock status (Admin Functionality)
    private static void viewStatistics() {
        System.out.println("\n====== SYSTEM STATISTICS ======");
        System.out.println("Total Customers: " + customerCount);
        System.out.println("Total Orders Placed: " + orderCount);
        
        double totalRevenue = 0;
        for (int i = 0; i < orderCount; i++) {
            totalRevenue += orders[i].calculateTotalOrderPrice();
        }
        System.out.println("Total Revenue: " + totalRevenue + " Taka");
        
        int totalStockAvailable = 0;
        for (int i = 0; i < menu.length; i++) {
            if (menu[i] != null) {
                totalStockAvailable += menu[i].getQuantity();
            }
        }
        System.out.println("Total Stock Available: " + totalStockAvailable + " units");
        System.out.println("==============================");
    }
    

    // Method to view orders placed by the currently logged-in customer (Customer Functionality)
    private static void viewMyOrders() {
        System.out.println("\n======= MY ORDERS =======");
        boolean hasOrders = false;
        for (int i = 0; i < orderCount; i++) {
            if (orders[i].getCustomer().getCustomerID() == currentCustomer.getCustomerID()) {
                orders[i].showOrderSummary();
                hasOrders = true;
            }
        }
        if (!hasOrders) {
            System.out.println("You have not placed any orders yet.");
        }
    }


    // Method to initialize the menu with predefined food items (Called at application startup time)
    private static void initializeMenu() {
        menu[0] = new Burger(1, "Cheese Burger", 250, 10, "Beef");
        menu[1] = new Burger(2, "Chicken Burger", 220, 8, "Chicken");
        menu[2] = new Burger(3, "Spicy Burger", 280, 6, "Beef");
        menu[3] = new Burger(4, "Mutton Burger", 320, 5, "Mutton");

        menu[4] = new Pizza(5, "Pepperoni Pizza", 550, 5, "Large");
        menu[5] = new Pizza(6, "Vegetarian Pizza", 480, 7, "Medium");
        menu[6] = new Pizza(7, "BBQ Chicken Pizza", 600, 4, "Large");
        menu[7] = new Pizza(8, "Margherita Pizza", 450, 6, "Small");

        menu[8] = new Drink(9, "Cola", 60, 20, 250);
        menu[9] = new Drink(10, "Fanta Orange", 70, 15, 250);
        menu[10] = new Drink(11, "Iced Tea", 80, 12, 300);
        menu[11] = new Drink(12, "Water Bottle", 40, 25, 500);
    }


    // Method to register a new customer with input details and store in the customers array (Customer Functionality)
    private static void registerCustomer() {
        System.out.println("\n========= CUSTOMER REGISTRATION =========");

        int customerId = nextCustomerID++;

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Set a login password: ");
        String loginPassword = sc.nextLine();

        currentCustomer = new Customer(customerId, customerName, phone, loginPassword);
        
        // Store customer in array
        if (customerCount < customers.length) {
            customers[customerCount++] = currentCustomer;
        }

        System.out.println("\nRegistration successful!");
        System.out.println("Your Customer ID: " + customerId);
        System.out.println("You can now login with this ID and your password.\n");
        currentCustomer.showCustomerDetails();
    }

    

    // Method to login existing customer by verifying ID and password against registered customers array (Customer Functionality)
    private static boolean loginExistingCustomer() {
        System.out.println("\n========= CUSTOMER LOGIN =========");
        
        int attempts = 3;
        while (attempts > 0) {
            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            // Search for customer in registered customers array
            for (int i = 0; i < customerCount; i++) {
                if (customers[i] != null && 
                    customers[i].getCustomerID() == id && 
                    customers[i].getLoginPassword().equals(pass)) {
                    
                    currentCustomer = customers[i];
                    System.out.println("\nLogin Successful! Welcome " + currentCustomer.getCustomerName());
                    return true;
                }
            }

            attempts--;
            if (attempts > 0) {
                System.out.println("Invalid ID or Password! Attempts remaining: " + attempts);
            }
        }
        
        System.out.println("Login failed after 3 attempts!");
        return false;
    }


    // Method to display the food menu with item details and stock status (Customer Functionality)
    private static void browseFoodMenu() {
        System.out.println("\n========== FOOD MENU ==========");
        System.out.println("Format: [ID] Item Name | Price | Stock Status");
        System.out.println("=".repeat(50));
        for (int i = 0; i < menu.length; i++) {
            menu[i].showDetails();
            System.out.println("  Stock Available: " + menu[i].getQuantity() + " units - " + menu[i].getStockStatus());
        }
        System.out.println("=".repeat(50));
    }


    // Method to handle the order placement process including adding items, viewing summary, and confirming order (Customer Functionality)
    private static void placeOrder() {

        //Fixed order ID generation associated with current customer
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
                    addItemsToOrder(order);
                    break;

                case 3:
                    order.showOrderSummary();
                    break;

                case 4:
                    completeOrder(order);
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (orderChoice != 4);
    }


    // Method to add items to the order with stock checks and quantity input (Customer Functionality)
    private static void addItemsToOrder(Order order) { 
        boolean addMore = true;
        while (addMore) {
            System.out.print("\nEnter Food Item ID: ");
            int itemId = sc.nextInt();
            sc.nextLine();

            FoodItem selectedItem = null;
            for (int i = 0; i < menu.length; i++) {
                if (menu[i].getItemID() == itemId) {
                    selectedItem = menu[i];
                    break;
                }
            }

            if (selectedItem != null) {
                System.out.println("Selected Item: " + selectedItem.getItemName());
                System.out.println("Current Stock Available: " + selectedItem.getQuantity() + " units (" + selectedItem.getStockStatus() + ")");
                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();
                sc.nextLine();

                // Check stock before adding
                if (selectedItem.isStockAvailable(qty)) {
                    order.addItem(selectedItem, qty);
                } else {
                    System.out.println("ERROR: Not enough stock! Only " + selectedItem.getQuantity() + " units available.");
                }

                System.out.print("\nAdd another item? (yes/no): ");
                String response = sc.nextLine().trim().toLowerCase();
                addMore = response.equals("yes") || response.equals("y");

            } else {
                System.out.println("Invalid Item ID!");
            }
        }
    }


    // Method to complete the order by showing final summary and asking for confirmation before storing the order (Customer Functionality)
    private static void completeOrder(Order order) {
        System.out.println("\nFINAL ORDER SUMMARY");
        order.showOrderSummary();

        System.out.print("\nConfirm order? (yes/no): ");
        String confirmation = sc.nextLine().trim().toLowerCase();

        if (confirmation.equals("yes") || confirmation.equals("y")) {
            // Store order in array
            if (orderCount < orders.length) {
                orders[orderCount++] = order;
            }
            System.out.println("\nOrder placed successfully!");
            System.out.println("Order ID: " + order.getOrderID());
        } else {
            System.out.println("\nOrder cancelled.");
        }
    }
}



