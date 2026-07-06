// Project: Entertainment Booking System
// Author: Alfaisal Bahareth


// I imported all necessary packages 

import java.text.* ;
import java.util.* ;

// it's defined as default , since the abstract
// class Event is only indented to be used within 
// the package ( the default package )

abstract class Event implements Comparable<Event> {
    
    // Declaring all private data fields / attributes
    
    private String Name ;
    private Date SDate;
    private Date EDate;
    private double Price;
    private String City;
    private String Address;
    private String TargetedAudience;    
    private int AvailableTickets;
    
    // Declaring/creating the constructor
    
    public Event(String Name, Date SDate, Date EDate, double Price,
                 String City, String Address, String TargetedAudience, int AvailableTickets){
        
        this.Name = Name;
        this.SDate = SDate;
        this.EDate = EDate;
        this.Price = Price;
        this.City = City;
        this.Address = Address;
        this.TargetedAudience = TargetedAudience;    
        this.AvailableTickets = AvailableTickets;
        
    }
    
    // Setters & Getters for private data fields

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public Date getSDate() {
        return SDate;
    }

    public void setSDate(Date SDate) {
        this.SDate = SDate;
    }

    public Date getEDate() {
        return EDate;
    }

    public void setEDate(Date EDate) {
        this.EDate = EDate;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double Price) {
        this.Price = Price;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String City) {
        this.City = City;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String Address) {
        this.Address = Address;
    }

    public String getTargetedAudience() {
        return TargetedAudience;
    }

    public void setTargetedAudience(String TargetedAudience) {
        this.TargetedAudience = TargetedAudience;
    }

    public int getAvailableTickets() {
        return AvailableTickets;
    }

    public void setAvailableTickets(int AvailableTickets) {
        this.AvailableTickets = AvailableTickets;
    }
    
    // the overriden toString method 
    
    @Override
    public String toString() {
        SimpleDateFormat MyPrintDateFormat = new SimpleDateFormat("dd/MM/yyyy");
       
        return "Name:" + Name + 
               ", Dates:" + MyPrintDateFormat.format(SDate) +
               " - " + MyPrintDateFormat.format(EDate) + 
               ", City: " + City + 
               ", Address: " + Address + 
               ", Price: " + Price + 
                ", Target Audience: " + TargetedAudience + 
                ", Tickets Available: " + AvailableTickets ;
    }
    
    
}
        