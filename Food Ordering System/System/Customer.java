package System;


//To store customer information and enable login/registration.
public class Customer {
    private int customerID;
    private String customerName;
    private String customerContactInfo;
    private String loginPassword; //for login purposes
    

    //Constructor for Customer class
    public Customer(int customerID, String customerName, String customerContactInfo, String loginPassword){
        this.customerID = customerID;
        this.customerName = customerName;
        this.customerContactInfo = customerContactInfo;
        this.loginPassword = loginPassword;
    }

    //getter
    public int getCustomerID(){
        return customerID;
    }
    public String getCustomerName(){
        return customerName;
    }
    public String getCustomerContactInfo(){
        return customerContactInfo;
    }
    public String getLoginPassword(){
        return loginPassword;
    }
    //Method to show customer details
    public void showCustomerDetails(){
        System.out.println("Customer ID: " + getCustomerID() +
        " | Name: " + getCustomerName() +
        " | Contact: " + getCustomerContactInfo());
    }
}

