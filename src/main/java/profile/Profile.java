/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package profile;

import enums.Visibility;
/**
 * @author Owner
 * Profile basics for each person on the app - user, counsellor or admin
 */
public class Profile {
            
    private String bio;
    private Visibility visibility;
    private boolean showEmail;
    private boolean showCounty;
    private boolean showPhoneNum;

        public Profile(String bio, Visibility visibility){
        setBio(bio);
        setVisibility(visibility);
        this.showCounty = false;
        this.showEmail = false;
        this.showPhoneNum = false;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        if(bio == null || bio.length() > 500){
            throw new IllegalArgumentException("Please enter a short bio");
        }
        this.bio = bio;
    }

    public Visibility getVisibility() {
        return visibility;
    }

    public void setVisibility(Visibility visibility) {
        if (visibility == null){
            throw new IllegalArgumentException("Profile visibility must be set");
        }
        this.visibility = visibility;
    }

    public boolean isShowEmail() {
        return showEmail;
    }

    public void setShowEmail(boolean showEmail) {
        this.showEmail = showEmail;
    }

    public boolean isShowCounty() {
        return showCounty;
    }

    public void setShowCounty(boolean showCounty) {
        this.showCounty = showCounty;
    }

    public boolean isShowPhoneNum() {
        return showPhoneNum;
    }

    public void setShowPhoneNum(boolean showPhoneNum) {
        this.showPhoneNum = showPhoneNum;
    }
    
    
 
    @Override
    public String toString(){
        return bio + " | " + visibility;
    }
}
