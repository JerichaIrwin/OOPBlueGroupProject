/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package person;

import enums.AccountType;
import enums.County;
import enums.Speciality;
import enums.Visibility;
import java.time.LocalDate;
import java.util.ArrayList;
import location.Location;
import profile.Profile;
import qualification.Qualification;


/**
 * @author Jericha
 * lists all account holders, allows for searching and removing accounts
 */
public class PersonManager {
    private ArrayList<Person> person = new ArrayList<>();//list of all account holders regardless of type
       
    public void addPerson(Person a){//adding a new person, checks for empty info or if they've already signed up
    if (a == null){
        throw new IllegalArgumentException("No Person information");
    }
    if (findByEmail(a.getEmail()) != null) {
        throw new IllegalArgumentException("This email is already registered");
    }
    person.add(a);
    }
    
    public ArrayList<Person> getAllAccounts(){//lists all the accounts
        return new ArrayList<>(person);
    }
    
    public ArrayList<Person> findByName(String name){//brings back list of names that have searched term in them (not case sensitive)
        ArrayList<Person> names = new ArrayList<>();
        String searched = name.trim().toLowerCase();
        for (Person a : person) {
            if(a.getName().toLowerCase().contains(searched)){
                names.add(a);
            }
        }
        return names;
    }
    
    public Person findByEmail(String email){//brings account that match the searched email address(not case sensitive)
        for (Person a : person) {
            if (a.getEmail().equalsIgnoreCase(email)){
                return a;
            }
        }
        return null;
    }
    
    public Person findById(String accountId){//brings back account that matches the searched ID(not case sensitive)
        for (Person a : person) {
            if (a.getAccountId().equalsIgnoreCase(accountId)){
                return a;
            }
        }
        return null;
    }
    
    public boolean removeAccount(String id){
        return person.removeIf(a -> a.getAccountId().equals(id));
    }
    
    public ArrayList<Counsellor> counsellor(County county, Speciality speciality){
        ArrayList<Counsellor> results = new ArrayList<>();
        for (Person a : person) {
            if (a instanceof Counsellor){
                Counsellor c = (Counsellor) a;
                boolean countyTrue = (county == null) || c.getLocation().isInCounty(county);
                boolean specialityTrue = (speciality == null) || c.getSpeciality() == speciality;
                if (c.isVerified() && c.getStatus() == AccountType.ACTIVE && countyTrue && specialityTrue){
                    results.add(c);
                }
            }
        }
    return results;    
    }
    
}
