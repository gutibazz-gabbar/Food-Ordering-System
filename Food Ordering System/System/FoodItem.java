package System;


//use abstract class to create a base class for all food items, allowing for polymorphism and code reuse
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

    //getters
    public int getItemID() {
        return itemID;
    }

    public String getItemName(){
        return itemName;

    }

    public double getItemPrice(){
        return itemPrice;

    }

    public int getQuantity(){
        return quantity;

    }

    //setters
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Reduce stock
    public void reduceQuantity(int amount) {
        if (amount > 0 && this.quantity >= amount) {
            this.quantity -= amount;
        }
    }

    // Check if stock is available
    public boolean isStockAvailable(int requestedQuantity) {
        return requestedQuantity > 0 && this.quantity >= requestedQuantity;
    }

    // Get stock status
    public String getStockStatus() {
        if (this.quantity > 5) {
            return "In Stock";
        } else if (this.quantity > 0) {
            return "Low Stock";
        } else {
            return "Out of Stock";
        }
    }

    // Abstract method (Polymorphism) | Each food type displays info differently
    public abstract void showDetails();


}
