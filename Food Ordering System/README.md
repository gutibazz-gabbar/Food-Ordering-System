# Food Ordering System

A console-based Food Ordering System in Java that allows customers to browse food items, place orders, and calculate total bills.

## Features

- **Customer Registration**
  - Simple registration with ID, name, and phone number
  - No complex validations

- **Browse Food Menu**
  - Browse available food items with details
  - View item prices, quantities, and special properties

- **Place Orders**
  - Select food items by ID
  - Specify quantity for each item
  - Check order summary with total bill calculation

- **Food Categories** (3 categories as per scenario)
  - **Burgers**: With burger type (e.g., Beef, Chicken)
  - **Pizzas**: With size information (e.g., Large, Medium)
  - **Drinks**: With volume in ml

## Project Structure

```
Food Ordering System/
├── System/
│   ├── Main.java              # Main application class
│   ├── Customer.java          # Customer entity class
│   ├── Order.java             # Order management class
│   ├── OrderItem.java         # Individual order item
│   ├── FoodItem.java          # Abstract food item base class
│   ├── Burger.java            # Burger implementation
│   ├── Pizza.java             # Pizza implementation
│   └── Drink.java             # Drink implementation
├── .vscode/
│   └── tasks.json             # VS Code build tasks
└── README.md                  # This file
```

## How to Compile and Run

### Using VS Code

Press **`Ctrl+Shift+B`** to compile and run the application.

### Using Command Line

```bash
cd "path/to/Food Ordering System"
javac -d . System/*.java
java System.Main
```

## How to Use

### System Flow

1. **Register as a Customer**
   - Enter your ID
   - Enter your name
   - Enter your phone number

2. **Main Menu**
   ```
   1. Browse Food Menu
   2. Place Order
   3. Exit
   ```

3. **Browse Food Menu**
   - View all available food items with prices and details
   - Note the item IDs for ordering

4. **Place Order**
   - Enter item ID
   - Enter quantity
   - View order summary
   - See total bill calculation

## OOP Principles Demonstrated

### 1. **Encapsulation**
- Private fields in Customer, Order, and FoodItem classes
- Public getter methods to access data
- Data hiding with proper access control

### 2. **Inheritance**
- `FoodItem` is an abstract base class
- `Burger`, `Pizza`, and `Drink` extend `FoodItem`
- Subclasses inherit common properties (ID, name, price, quantity)

### 3. **Polymorphism**
- Abstract method `showDetails()` overridden in each subclass
- Each food category displays information in its own way
- Method overriding based on object type

### 4. **Abstraction**
- `FoodItem` abstract class defines the contract
- Specific implementations in Burger, Pizza, Drink classes
- Hides complex details behind simple interface

## Class Descriptions

### Main Class
- Initializes the food menu
- Manages customer registration
- Handles main program flow (Browse, Order, Exit)
- Processes order placement

### Customer Class
- Stores customer information (ID, name, contact)
- Provides getter methods
- Displays customer details

### Order Class
- Manages order items
- Calculates total price
- Displays order summary with customer details

### OrderItem Class
- Represents individual items in an order
- Links FoodItem with quantity
- Calculates item total price

### FoodItem (Abstract Class)
- Base class for all food items
- Defines common properties: itemID, itemName, itemPrice, quantity
- Abstract method: `showDetails()`
- Methods: getters for all properties, `reduceQuantity()`

### Burger (extends FoodItem)
- Specific property: `burgerType` (e.g., "Beef")
- Implements `showDetails()` to show burger-specific information

### Pizza (extends FoodItem)
- Specific property: `pizzaType` (e.g., "Large")
- Implements `showDetails()` to show pizza-specific information

### Drink (extends FoodItem)
- Specific property: `volume` (in ml)
- Implements `showDetails()` to show drink-specific information

## System Requirements

- Java SE 11 or higher
- Windows, Linux, or Mac OS
- Terminal or Command Prompt

## Example Menu Items

```
1. Cheese Burger (Type: Beef) - 250 Taka | Stock: 10
2. Pepperoni Pizza (Size: Large) - 550 Taka | Stock: 5
3. Cola (Volume: 250ml) - 60 Taka | Stock: 20
```

## Notes

- All data is stored during runtime only
- No persistent file storage
- No database required (as per requirements)
- Simple console-based interface

## Author

Student Project - OOP in Java SE 216 & Lab SE 217  
DIU (Dhaka International University)  
Spring 2026
