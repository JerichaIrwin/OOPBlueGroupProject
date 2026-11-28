/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qualification;

import enums.QualificationVerified;
import interfaces.Verifiable;

/**
 *@author Owner
 * Counsellor qualification details for verification
 */
public class Qualification implements Verifiable {
        
    private String qualificationType;
    private String accreditedBy;
    private int yearEarned;
    private QualificationVerified verified;
    
    public Qualification(String qualificationType, String accreditedBy, int yearEarned, 
    QualificationVerified verified){
        setQualificationType(qualificationType);
        setAccreditedBy(accreditedBy);
        setYearEarned(yearEarned);
        setVerified(verified);
    }
    
    public String getQualificationType(){
        return qualificationType;
    }
    
    public void setQualificationType(String qualificationType){
        if(qualificationType == null || qualificationType.trim().isEmpty()){
            throw new IllegalArgumentException("Qualification cannot be empty");
        }
        this.qualificationType=qualificationType;
    }

    public String getAccreditedBy() {
        return accreditedBy;
    }

    public void setAccreditedBy(String accreditedBy) {
        if(accreditedBy == null || accreditedBy.trim().isEmpty()){
            throw new IllegalArgumentException("Accredited Institute must be entered");
        }
        this.accreditedBy = accreditedBy;
    }

    public int getYearEarned() {
        return yearEarned;
    }

    public void setYearEarned(int yearEarned) {
        if(yearEarned <= 1900 || yearEarned > 2026){
            throw new IllegalArgumentException("Invalid year entered. Try again");
        }
        this.yearEarned = yearEarned;
    }

    public QualificationVerified getVerified() {
        return verified;
    }

    public void setVerified(QualificationVerified verified) {
        if (verified == null){
            throw new IllegalArgumentException("Verification status must be set");
        }
        this.verified = verified;
    }

    @Override
    public String toString(){
        return qualificationType + accreditedBy + yearEarned + verified;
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
}
