// Project: Entertainment Booking System
// Author: Alfaisal Bahareth


// I imported all necessary packages 

import java.util.*;

public class Concert extends Event {
    
    // Declaring the private data field / attribute performers
    
    private String performers ;
    
    // Declaring/creating the constructor
    
    public Concert(String Name, Date SDate, Date EDate, String City, String Address, 
                   double Price, int AvailbleTickets, String TargetedAudince, String performers) {
        super(Name, SDate, EDate, Price, City, Address, 
 TargetedAudince, AvailbleTickets);
        
        this.performers = performers;
    }
    
    // Setters & Getters for private data fields

    public String getPerformers() {
        return performers;
    }

    public void setPerformers(String performers) {
        this.performers = performers;
    }
    
    // methods to be overridden and have their own special implementaion
    
    // the overriden compareTo method 
    
    @Override
    public int compareTo(Event someEvent) {
        
        if (!(someEvent instanceof Concert)) {
            throw new IllegalArgumentException("Cannot compare a Concert with a non-Concert instance.");
        }
       
        return this.getSDate().compareTo(((Concert) someEvent).getSDate());

    }
    
    // the overriden toString method 
    
    @Override
    public String toString(){
        return "AddingConcert{" + super.toString() + 
               ", Performers: " + performers + 
               "  } was successfully completed " ;
    }
    
}
