package System;


//Inherit Pizza class from FoodItem class
public class Pizza extends FoodItem {
    private String pizzaType;
    public Pizza( int itemID, String itemName, double itemPrice, int quantity , String pizzaType){
        super(itemID, itemName, itemPrice, quantity); // Call the constructor of the superclass (FoodItem)
        this.pizzaType = pizzaType;
    }
    //getter
    public String getPizzaType(){
        return pizzaType;
    }

    @Override // Override the showDetails method to include pizza type(Polymorphism)
    public void showDetails(){
        System.out.println("ID: " + getItemID() +
    " | Pizza: " + getItemName() +
    " | Type: " + getPizzaType() +
    " | price: " + getItemPrice() +
    " | Stock: " + getQuantity());

    }
}
