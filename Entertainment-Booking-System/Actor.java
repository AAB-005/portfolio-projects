// Project: Entertainment Booking System
// Author: Alfaisal Bahareth


public class Actor {
    
    // Declaring data fields / attributes
    
    private String Name;
    private char Gender;
    private int BirthYear ;
    
    // Declaring/creating the constructor
    
    public Actor(String Name, char Gender , int BirthYear){
        this.Name = Name;
        this.Gender = Gender;
        this.BirthYear = BirthYear;
    }
    
    
    // Setters & Getters for private data fields

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }
    
    public char getGender() {
        return Gender;
    }

    public void setGender(char Gender) {
        this.Gender = Gender;
    }

    public int getBirthYear() {
        return BirthYear;
    }

    public void setBirthYear(int BirthYear) {
        this.BirthYear = BirthYear;
    }
    
    // the overriden toString method 
    
    @Override
    public String toString(){
        return Name;
    }
    
    
    
}
