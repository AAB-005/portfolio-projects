// Project: Entertainment Booking System
// Author: Alfaisal Bahareth

// I imported all necessary packages 

import java.util.*;
import java.text.*;

public class Festival extends Event{
    
    // Declaring the private data fields / attributes
    
    private String[] FoodVenues;
    private String[] Activity;
    
    // Declaring/creating the constructor
    
    public Festival(String Name, Date SDate, Date EDate, double Price, String City, String Address, String TargetedAudince, int AvailbleTickets, String[] FoodVenus, String[] Activity) {
        super(Name, SDate, EDate, Price, City, Address, TargetedAudince, AvailbleTickets); 
        this.FoodVenues = FoodVenus;
        this.Activity = Activity;
    }
    
    // Setters & Getters for private data fields

    public String[] getFoodVenus() {
        return FoodVenues;
    }

    public void setFoodVenus(String[] FoodVenus) {
        this.FoodVenues = FoodVenus;
    }

    public String[] getActivity() {
        return Activity;
    }

    public void setActivity(String[] Activity) {
        this.Activity = Activity;
    }
    
    
    // Methods
    
    // method to print the festivals contents in the 
    // Festival Sorted By Sorting Date table 
    public String getPrintedFoodVenues() {
    StringBuilder returnBuilder = new StringBuilder("[");
    for (int i = 0; i < FoodVenues.length; i++) {
        returnBuilder.append(FoodVenues[i]);
        if (i < FoodVenues.length - 1) { // Append a comma only if it's not the last item
            returnBuilder.append(", ");
        }
    }
    returnBuilder.append("]");
    return returnBuilder.toString();
    }
    
    // method to print the activities contents in the 
    // Festival Sorted By Sorting Date table
    public String getPrintedActivities() {
    StringBuilder builder = new StringBuilder("[");
    for (int i = 0; i < Activity.length; i++) {
        builder.append(Activity[i]);
        if (i < Activity.length - 1) { // Avoid adding comma after the last element
            builder.append(", ");
        }
    }
    builder.append("]");
    return builder.toString();
    }
    
    // I will use this method to display the Festivals sorted by Starting Date table in the correct format 
     public String printFestivalDetails() {
        SimpleDateFormat MyPrintDateFormat = new SimpleDateFormat("dd/MM/yy");
        return (String.format("%-28s %s-%s\t %-30s     %-18s  %d", 
             super.getName(), MyPrintDateFormat.format(super.getSDate()),
             MyPrintDateFormat.format(super.getEDate()), getPrintedFoodVenues(),
             getPrintedActivities(), getAvailableTickets()));
    }
    
    // methods to be overridden and have their own special implementaion
    
    // the overriden compareTo method
     
    @Override
    public int compareTo(Event someEvent) {
        
        if (!(someEvent instanceof Festival)) {
            throw new IllegalArgumentException("Cannot compare a Festival with a non-Festival instance.");
        }
       
        return this.getSDate().compareTo(((Festival) someEvent).getSDate());

    }
    
    // the overriden toString method
    
    @Override
    public String toString(){
        return "AddingFestival{" + super.toString() + 
               ", FoodVenues: " + getPrintedFoodVenues() + 
               ", Activities: " + getPrintedActivities() + 
               "}  was successfully completed ";
    }
    
    
    
}
