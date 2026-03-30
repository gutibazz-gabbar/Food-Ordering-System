package System;


//To represent an item in an order, linking a FoodItem with the quantity ordered.
public class OrderItem {
    private FoodItem foodItem; //reference to the food item being ordered (object reference variable)
    private int orderedQuantity;

    public OrderItem(FoodItem foodItem, int orderedQuantity) {
        this.foodItem = foodItem;
        this.orderedQuantity = orderedQuantity;
        
    }

    //getter
    public FoodItem getFoodItem() {
        return foodItem;    
    }

    public int getOrderedQuantity() {
        return orderedQuantity;
    }

    public double calculateTotalPrice() {
        return foodItem.getItemPrice() * orderedQuantity;
    }

    public void showOrderItemDetails() {
        System.out.println("Ordered Item: " + foodItem.getItemName() +
        " | Quantity: " + orderedQuantity +
        " | Total Price: " + calculateTotalPrice() + " Taka");
    }
}
