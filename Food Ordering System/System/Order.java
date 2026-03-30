package System;



//Collection of items for one customer with order management.
public class Order {
    private int orderID;
    private Customer customer; //Reference to the customer who placed the order (Object reference variable)
    private OrderItem[] orderItems; //Array to hold items in the order 
    private int itemCount;
  

    //constructor for Order class
    public Order(int orderID, Customer customer){
        this.orderID = orderID;
        this.customer = customer;
        this.orderItems = new OrderItem[50]; //max 50 items in an order
        this.itemCount = 0; //initially no items in the order

    }
    
    // Getters
    public int getOrderID() {
        return orderID;
    }
    
    public Customer getCustomer() {
        return customer;
    }

    // Method to add an item to the order
    public void addItem(FoodItem foodItem, int quantity) {
        if (quantity <= 0){
            System.out.println("Invalid quantity. Must be greater than 0.");
            return;
        }

        if(quantity <=foodItem.getQuantity()){
            orderItems[itemCount] = new OrderItem(foodItem, quantity);
            itemCount++;

            foodItem.reduceQuantity(quantity);
            System.out.println("Added " + quantity + " of " + foodItem.getItemName() + " to the order.");
        }else{
            System.out.println("Not enough stock for " + foodItem.getItemName() + ". Available quantity: " + foodItem.getQuantity() + ". Requested quantity: " + quantity);
        }
        }
        


        // Method to calculate total price of the order
        public double calculateTotalOrderPrice(){
            double totalPrice = 0.0;
            for (int i = 0; i < itemCount; i++){
                totalPrice += orderItems[i].calculateTotalPrice();
            }
            return totalPrice;
        }


        // Method to display order summary
        public void showOrderSummary(){
            System.out.println("\n=========== Order Summary ===========");
            System.out.println("Order ID: " + orderID );
            System.out.println("Customer: " + customer.getCustomerName());
            System.out.println("------------------------------------");

            if(itemCount == 0){
                System.out.println("No items in the order.");
            }else{
                for(int i =0; i<itemCount; i++){
                    orderItems[i].showOrderItemDetails();
                }

                System.out.println("------------------------------------");
                System.out.println("Total Order Price: " + calculateTotalOrderPrice() + " Taka");
            }
            System.out.println("====================================");
        }
    }
    
    

