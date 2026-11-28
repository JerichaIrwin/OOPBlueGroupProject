/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package location;

import enums.County;
/**
 *@author Owner
 * setting location for counsellor bookings and meet-ups, used for searching by area
 */
public class Location {
    
    private County county;
    
    public Location(County county){
        setCounty(county);
    }
       
    public County getCounty(){
        return county;
    }
    
    public void setCounty(County county){
        if(county == null){
            throw new IllegalArgumentException("County must be choosen");
        }
        this.county=county;
    }
    
    public boolean isInCounty(County countyCheck){
        return county == countyCheck;
    }
    
    @Override
    public String toString(){
        return county.toString();
    }
}
