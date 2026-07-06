// Project: Entertainment Booking System
// Author: Alfaisal Bahareth

// I imported all necessary packages 

import java.util.* ;
import java.text.SimpleDateFormat ;

public class Movie extends Event{
    
    // Declaring data fields / attributes
    
    private String Language;
    private double Rating;
    private String Genre;
    
    // This data field / attribute represents an aggregation relationship
    // "Movie" Class aggregates the "Actor" class
    
    private Actor actor;
    
    // Declaring/creating the constructor
    
    public Movie(String Name, Date SDate, Date EDate, double Price,
                 String City, String Address, String Language, String TargetedAudience, 
                 double Rating, int AvailableTickets, String Genre, Actor actor ){
        
        // In have to call / invoke the superclass's constructor 
        // as it does not provide a no-arg constructor in the superclass
        super(Name, SDate, EDate, Price, City, Address, TargetedAudience, AvailableTickets);
        
        this.Language = Language;
        this.Rating = Rating;
        this.Genre = Genre;
        this.actor = actor;
        
    }
    
    // Setters & Getters for private data fields
    
    public String getLanguage() {
        return Language;
    }

    public void setLanguage(String Language) {
        this.Language = Language;
    }

    public double getRating() {
        return Rating;
    }

    public void setRating(double Rating) {
        this.Rating = Rating;
    }

    public String getGenre() {
        return Genre;
    }

    public void setGenre(String Genre) {
        this.Genre = Genre;
    }

    public Actor getActor() {
        return actor;
    }

    public void setActor(Actor Actor) {
        this.actor = Actor;
    }
    
    // I will use this method to display the Movies sorted by rating table in the correct format
    
    public String printMovieDetails() {
        SimpleDateFormat MyPrintDateFormat = new SimpleDateFormat("dd/MM/yy");
        return (String.format("%-28s %s-%s      %-19s %.1f\t\t %d", 
                super.getName(), 
                MyPrintDateFormat.format(super.getSDate()), 
                MyPrintDateFormat.format(super.getEDate()), 
                actor.getName(), Rating, 
                super.getAvailableTickets()));
    }
    
    
    // methods to be overridden and have their own special implementaion
    
    // the overriden compareTo method 
    
    @Override
    public int compareTo(Event someEvent) {
        
        // to ensure that only movie objects are passed as arguments
        if(someEvent instanceof Movie){
            Movie someMovie = (Movie) someEvent;
            
            if(this.Rating > someMovie.getRating()) {
                return -1;
            } else if (this.Rating < someMovie.getRating()) {
                return 1;
            } else {
                return 0 ;
            }
        
            // to ensure that only movie objects are passes as arguments
        } else {
            throw new IllegalArgumentException("Cannot compare Event with non-Movie instance");
        }
            
        
    }
    
    // the overriden toString method 
    
    @Override
    public String toString(){
        return "AddingMovie{" + super.toString() + 
               ", Rating:" + Rating + 
               ", Language:" + Language +
               ", Genre:" + Genre +
               ", Actor: " + actor + 
               " } was successfully completed" ;
    }
    
    
    
    
}
