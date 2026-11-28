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
    
    public Profile(String bio, Visibility visibility){
        setBio(bio);
        setVisibility(visibility);
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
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
    
    @Override
    public String toString(){
        return bio + visibility;
    }
}
