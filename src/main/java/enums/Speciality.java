/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package enums;

/**
 * @author Jericha
 * Added the specific counsellor services offered
 */
public enum Speciality {
    ADDICTION("Addiction"),
    GRIEF("Grief"),
    RELATIONSHIPS("Relationships"),
    STRESS("Stress"),
    TRAUMA("Trauma"),
    ANXIETY("Axiety"),
    DEPRESSION("Depression");  
    
    private final String speciality;
    
    Speciality(String speciality){
        this.speciality = speciality;
    }
    
    @Override
    public String toString(){
        return speciality;
    }
}
