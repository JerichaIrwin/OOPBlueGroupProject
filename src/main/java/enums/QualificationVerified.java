/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package enums;

/**
 *@author Jericha
 * shows if counsellor qualfications are verified to app standards
 */
public enum QualificationVerified {
    PENDING("Pending"),
    VERIFIED("verified"),
    REJECTED("Rejected");
    
    private final String qualificationVerified;
    
    QualificationVerified(String qualificationVerified){
        this.qualificationVerified = qualificationVerified;
    }
    
    @Override
    public String toString(){
        return qualificationVerified;
    }
}
