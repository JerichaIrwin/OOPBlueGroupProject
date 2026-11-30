/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package location;

import enums.County;
/**
 *@author Jericha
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
            throw new IllegalArgumentException("County must be chosen");
        }
        this.county=county;
    }
    
    public boolean isInCounty(County preferred){
        if(county == County.NO_PREFERENCE || preferred == County.NO_PREFERENCE){
            return true;
        }
        return county == preferred;
    }
    
    @Override
    public String toString(){
        return county.toString();
    }
}
