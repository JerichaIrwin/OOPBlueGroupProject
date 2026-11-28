/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package person;

import enums.AccountType;
import profile.Profile;
import interfaces.Storable;
        
import java.time.LocalDate;
import java.time.Period;
import java.util.*;

/**
 * @author Jericha
 * Parent class for the different account types on the app - user, counsellor or administrator
 */
public abstract class Person implements Storable {
    private static int nextNumber = 1;//default account no
    private final String accountId;//for account holder unique id
    private String name;//name of account holder
    private String email;//account holder email
    private String phoneNum;//account holder phone number
    private LocalDate dateOfBirth;//account holder date of birth
    private Profile profile;
    private AccountType status;//account activity level - active or inactive(blocked/closed)
    private ArrayList<String> blockedAccounts = new ArrayList<>();//list of other accounts blocked by an account holder, if any

    public Person(String name, String email, String phoneNum, LocalDate dateOfBirth, Profile profile) {
        this.accountId = "Acc" + nextNumber; nextNumber++;
        setName(name);
        setEmail(email);
        setPhoneNum(phoneNum);
        setDateOfBirth(dateOfBirth);
        setProfile(profile);
        this.status = AccountType.ACTIVE;
    }

    public void setName(String name) {
        if(name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Please enter your name");
        }
        this.name = name.trim();
    }

    public void setEmail(String email) {
        if(email == null || email.contains(" ") || !email.contains("@") || !email.contains(".")){
            throw new IllegalArgumentException("Please enter a valid email address");
        }
        this.email = email;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        if(dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("Please enter a valid date of birth");
        }
        this.dateOfBirth = dateOfBirth;
    }

    public void setStatus(AccountType status) {
        if (status == null){
            throw new IllegalArgumentException("Account status must be set");
        }
        this.status = status;
    }
    
    public void setProfile(Profile profile) {
        if (profile == null){
            throw new IllegalArgumentException("Profile must be created");
        }
        this.profile = profile;
    }
    
    public void setPhoneNum(String phoneNum) {
        if (phoneNum == null){
            throw new IllegalArgumentException("Please enter your phone number");
        }
        this.phoneNum = phoneNum;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public Profile getProfile() {
        return profile;
    }

    public AccountType getStatus() {
        return status;
    }
    
    
}
