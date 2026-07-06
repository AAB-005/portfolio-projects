// Project: Entertainment Booking System
// Author: Alfaisal Bahareth

// I imported all necessary packages 

import java.util.*;

public class Booking {
    
    // Declaring the private data fields / attributes
    
    private String BookingID;
    
    // These data fields / attributes represent an aggregation relationship
    // "Booking" class aggregates the "Customer" class
    // "Booking" class aggregates the "Event" class
    
    private Customer Customer;
    private ArrayList<Event> Events;
    
    private double discount;
    private double finalTotalPrice;
    
    // Declaring/creating the constructor
    
    public Booking(String BookingID, Customer customer, ArrayList<Event> events){
        this.BookingID = BookingID;
        this.Customer = customer;
        this.Events = events;
        
        for(int x = 0 ; x < events.size() ; x++){
           events.get(x).setAvailableTickets(((events.get(x).getAvailableTickets()) - 1));
        }
        
        
        
    }
    
    // Setters & Getters for private data fields

    public String getBookingID() {
        return BookingID;
    }

    public void setBookingID(String BookingID) {
        this.BookingID = BookingID;
    }

    public Customer getCustomer() {
        return Customer;
    }

    public void setCustomer(Customer customer) {
        this.Customer = customer;
    }

    public ArrayList<Event> getEvents() {
        return Events;
    }

    public void setEvents(ArrayList<Event> events) {
        this.Events = events;
    }
    
    public double getFinalTotalPrice() {
        return finalTotalPrice;
    }
    
    // Methods
    
    public double getDiscount() {
        if (Customer.getCustomerAge() <= 3) {
            return 100;
        } else if (Customer.getCustomerAge() <= 15) {
            return 50;
        }
        return discount;
    }
    
    // the overriden toString method 
    
    @Override
        public String toString() {
        String R = "------------------------- Invoice Details -------------------------\r\n"
                + "Booking# " + BookingID + "\r\n"
                + "Customer #:   " + Customer.getCustomerID() + "\r\n"
                + "-------------------------------------------------------------------\r\n"
                + "Event               	Price   	Discount	Final_price\r\n";
        double totalBeforeDiscount = 0;
        int DiscountedEvents = 0;

        for (int i = 0; i < Events.size(); i++) {
            double Discount = 0;
            double Price = (Events.get(i).getPrice());
            double FinalPrice = Price;
            if (Events.get(i) instanceof Festival) {
                Discount = getDiscount();
            }
            if (Discount > 0 && Discount != 100) {
                DiscountedEvents++;
                FinalPrice *= (Discount / 100);
            }
            if (Discount == 100) {
                DiscountedEvents++;
                FinalPrice = 0;
            }
            R += String.format("%-23s %1.2f     \t%2.1f%%\t\t%.2f\r\n", Events.get(i).getName(), Price, Discount, FinalPrice);

            totalBeforeDiscount += Price;
            finalTotalPrice += FinalPrice;

        }
        R += "-------------------------------------------------------------------\r\n";
        R += "Number of discount items: " + DiscountedEvents + "\r\n";
        R += String.format("- Total Price: %.2f\r\n", totalBeforeDiscount);
        R += String.format("- Final Price: %.2f\r\n", finalTotalPrice);
        R += String.format("- Saving Amount: %.2f\r\n", totalBeforeDiscount - finalTotalPrice);
        R += "-------------------------------------------------------------------\r\n\r\n";

        return R;
    }
}
