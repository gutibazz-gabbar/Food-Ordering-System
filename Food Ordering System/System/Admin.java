package System;


//To represent an admin user with capabilities to manage the system.
public class Admin {
    private int adminID;
    private String adminName;
    private String adminPassword;
    

    // Constructor for Admin class
    public Admin(int adminID, String adminName, String adminPassword) {
        this.adminID = adminID;
        this.adminName = adminName;
        this.adminPassword = adminPassword;
    }
    
    // Getters
    public int getAdminID() {
        return adminID;
    }
    
    public String getAdminName() {
        return adminName;
    }
    
    public String getAdminPassword() {
        return adminPassword;
    }
    
    // Method to display admin details
    public void showAdminDetails() {
        System.out.println("Admin ID: " + adminID + " | Name: " + adminName);
    }
}
