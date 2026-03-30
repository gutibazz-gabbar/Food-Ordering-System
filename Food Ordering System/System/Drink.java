package System;


//Inherit Drink class from FoodItem class
public class Drink extends FoodItem {
    private int volume; //in ml
    public Drink(int itemID, String itemName, double itemPrice, int quantity, int volume){
        super(itemID, itemName, itemPrice, quantity); // Call the constructor of the superclass (FoodItem)
        this.volume = volume;
    }

    //getter
    public int getVolume(){
        return volume;
    }

    @Override // Override the showDetails method to include drink volume(Polymorphism)
    public void showDetails(){
        System.out.println("ID: " + getItemID() +
    " | Drink: " + getItemName() +
    " | Volume: " + getVolume() + "ml" +
    " | price: " + getItemPrice() +
    " | Stock: " + getQuantity());
    }
}
