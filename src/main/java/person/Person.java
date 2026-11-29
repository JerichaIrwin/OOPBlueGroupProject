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
    private AccountType status;//account activity level - active or inactive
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

    public String getAccountId() {
        return accountId;
    }

    public void setName(String name) {//doesnt allow name to be empty, removes trailing or leading spaces
        if(name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Please enter your name");
        }
        this.name = name.trim();
    }

    public void setEmail(String email) {//doesnt allow email to be empty and makes sure it is in the right format
        if(email == null || email.contains(" ") || !email.contains("@") || !email.contains(".")){
            throw new IllegalArgumentException("Please enter a valid email address");
        }
        this.email = email;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {//doesn't allow age to be empty or in the future
        if(dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("Please enter a valid date of birth");
        }
        this.dateOfBirth = dateOfBirth;
    }

    public void setStatus(AccountType status) {//doesn't allow the account to be inactive - accounts created as active by default
        if (status == null){
            throw new IllegalArgumentException("Account status must be set");
        }
        this.status = status;
    }
    
    public void setProfile(Profile profile) {//doesn't allow an account without an associated profile
        if (profile == null){
            throw new IllegalArgumentException("Profile must be created");
        }
        this.profile = profile;
    }
    
    public void setPhoneNum(String phoneNum) {//doesn't allow an account without a phone number - may need more formatting rules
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
    
    public int getAge(){//gets account holder age in years for verfication that they're over 18
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
    
    public void block(String otherAccountId){//account id of the account a person wants to block
        if (otherAccountId == null || otherAccountId.trim().isEmpty()){//doesn't allow block request to be empty
            throw new IllegalArgumentException("Please enter Account number to block");
        }
        if (otherAccountId.equals(accountId)){//doesn't let you block yourself
            throw new IllegalArgumentException("This is your account number. Please enter a different account number to block");
        }
        if (blockedAccounts.contains(otherAccountId)){//checks if the account number is already blocked
            throw new IllegalArgumentException("This account is already blocked");
        }
    }
    
    public boolean unblock(String otherAccountId){//unblocks account id
        return blockedAccounts.remove(otherAccountId);
    }
    
    public boolean isBlocked(String otherAccountId){//checks if account id is in the list of blocked users
        return blockedAccounts.contains(otherAccountId);
    }
    
    public abstract String getProfileType();//whether account is for a user, counsellor or admin
    public abstract String getAccountSummary();
    
    protected String getBasicAccountInfo(){
        return accountId + "|" + name + "|" + email + "|" + dateOfBirth + "|" + status;
    }
    
    @Override
    public String toString(){
        return getAccountSummary();
    }
}
