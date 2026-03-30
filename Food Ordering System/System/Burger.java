package System;


//Inherit Burger class from FoodItem class
public class Burger extends FoodItem {
    private String burgerType;
    public Burger( int itemID, String itemName, double itemPrice, int quantity, String burgerType){
        super(itemID, itemName, itemPrice, quantity); // Call the constructor of the superclass (FoodItem)
        this.burgerType = burgerType;

    }
    //getter
    public String getBurgerType(){
        return burgerType;
    }

    @Override // Override the showDetails method to include burger type(Polymorphism)
    public void showDetails(){
        System.out.println("ID: " + getItemID() +
    " | Burger: " + getItemName() +
    " | Type: " + getBurgerType() +
    " | price: " + getItemPrice() +
    " | Stock: " + getQuantity());
    }
}
