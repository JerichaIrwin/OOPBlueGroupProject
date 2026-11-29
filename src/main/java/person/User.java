/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package person;

import enums.County;
import profile.Profile;
import java.time.LocalDate;


/**
 * @author Jericha
 * class for a regular app user/account holder
 */
public class User extends Person{
    
    private County preferredCounty;//area used for walks and counsellor location preference
    
    public User(String name, String email, String phoneNum, LocalDate dateOfBirth, Profile profile, County preferredCounty){
        super(name, email, phoneNum, dateOfBirth, profile);
        setPreferredCounty(preferredCounty);
    }
    
    public County getPreferredCounty() {
        return preferredCounty;
    }

    public void setPreferredCounty(County preferredCounty) {
        if (preferredCounty == null){
            throw new IllegalArgumentException("Please set preferred County");
        }
        this.preferredCounty = preferredCounty;
    }

    @Override
    public String getProfileType() {
        return "User";
    }

    @Override
    public String getAccountSummary() {
       String text = getName() + " (User)";
           return text + " preferred area - " + preferredCounty;
    }
 

    @Override
    public String toFileString() {
        return "User" + "|" + getBasicAccountInfo() + "|" + preferredCounty.name();
    }
    
}
