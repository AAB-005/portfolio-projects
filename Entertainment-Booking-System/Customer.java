// Project: Entertainment Booking System
// Author: Alfaisal Bahareth

// I imported all necessary packages 

import java.util.*;
import java.text.*;

public class Customer {
    
    
    // Declaring the private data fields / attributes
    
    private String CustomerID;
    private String name;
    private char gender;
    private String email;
    private Date DateOfBirth;
    private String City;
    
    private int availableTickets;
    
    // Declaring/creating the constructor
    
    public Customer(String CustomerID, String name, char gender, String City ,String email, Date DateOfBirth) {
        this.CustomerID = CustomerID;
        this.name = name;
        this.gender = gender;
        this.email = email;
        this.DateOfBirth = DateOfBirth;
        this.City = City ;
    }
    
    // Setters & Getters for private data fields
    
    public String getCustomerID() {
        return CustomerID;
    }

    public void setCustomerID(String CustomerID) {
        this.CustomerID = CustomerID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getDateOfBith() {
        return DateOfBirth;
    }

    public void setDateOfBith(Date DateOfBith) {
        this.DateOfBirth = DateOfBith;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }

    public void setAvailableTickets(int availableTickets) {
        this.availableTickets = availableTickets;
    }
    
    
    
    // Methods
    
    public int getCustomerAge() {
        Date now = new Date();
        long timeDifference = now.getTime() - DateOfBirth.getTime();
        
        // i divided the age in milliseconds by 31.5 million to convert it to years
        
        int age  = (int) (timeDifference / 3.15e10);
        
        return age ;
    }
    
    // the overriden toString method 
    
    @Override
    public String toString() {
        SimpleDateFormat MyPrintDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        return "AddingCustomerCustomer Number :" + CustomerID + 
               " Name: " + name + 
               ", Email: " + email + 
               ", DateOfBirth: " + MyPrintDateFormat.format(DateOfBirth) +
               "} was successfully completed ";
    }
    
    
    
}
