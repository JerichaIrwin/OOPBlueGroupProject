/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package person;

import java.util.ArrayList;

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
    
    public Person findByEmail(String email){//brings back list of emails that match the searched email adress(not case sensitive)
        for (Person a : person) {
            if (a.getEmail().equalsIgnoreCase(email)){
                return a;
            }
        }
        return null;
    }
    
    public boolean removeAccount(String id){
        return person.removeIf(a -> a.getAccountId().equals(id));
    }
}
