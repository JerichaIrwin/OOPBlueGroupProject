/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package person;

import enums.QualificationVerified;
import enums.Speciality;
import enums.County;
import java.time.LocalDate;
import location.Location;
import profile.Profile;
import qualification.Qualification;
import interfaces.Verifiable;
import java.util.ArrayList;

/**
 * @author Jericha
 * class for a counsellor account holder
 */
public class Counsellor extends Person implements Verifiable {
        private Speciality speciality;//sets type of counselling that this account holder specialises in
        private Location location;//sets location that this account holder works in
        private ArrayList<Qualification> qualification = new ArrayList<>();//list of account holder qualifications, if any (needed to be a verified counsellor)
        private QualificationVerified verified;//verfication status of account holders qualifications, if any
        
    
    public Counsellor (String name, String email, String phoneNum, LocalDate dateOfBirth, Profile profile, Speciality speciality, Location location){
        super(name, email, phoneNum, dateOfBirth, profile);
        setSpeciality(speciality);
        setLocation(location);
        this.verified = QualificationVerified.PENDING;
    }

    public Speciality getSpeciality() {
        return speciality;
    }
    
    public void setSpeciality(Speciality speciality) {
        if(speciality == null){
            throw new IllegalArgumentException("Please choose your area of expertise");
        }
        this.speciality = speciality;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        if(location == null){
            throw new IllegalArgumentException("Please choose your preferred area");
        }
        this.location = location;
    }

    public void addQualification(Qualification q) {
        if(q == null){
            throw new IllegalArgumentException("Please provide your Qualification documentation");
        }
        qualification.add(q);
    }
    
    public ArrayList<Qualification> getQualification(){
        return new ArrayList<>(qualification);
    }
    
    @Override
    public boolean isVerified() {
        return verified == QualificationVerified.VERIFIED;
    }

    @Override
    public void approve() {
        verified = QualificationVerified.VERIFIED;
    }
    
    @Override
    public void reject() {
        verified = QualificationVerified.REJECTED;
    }

    @Override
    public String getProfileType() {
        return "Counsellor";
    }

    @Override
    public String getAccountSummary() {
        String text = getName() + " (Counsellor)";
           return text + " Specialises in " + speciality + ", based in - " + location;
    }

    @Override
    public String toFileString() {
        return "Counsellor" + "|" + getBasicAccountInfo() + "|" + speciality.name();
    }
    
    
}
