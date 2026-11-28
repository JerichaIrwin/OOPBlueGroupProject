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
    
    private String area;
    private String county;
    
    public Location(String area, String county){
        setArea(area);
        setCounty(county);
    }
    
    public String getArea(){
        return area;
    }
    
    public void setArea(String area){
        if(area == null){
            throw new IllegalArgumentException("Area cannot be empty");
        }
        this.area=area;
    }
    
    public String getCounty(){
        return county;
    }
    
    public void setCounty(String county){
        if(county == null){
            throw new IllegalArgumentException("County cannot be empty");
        }
        this.county=county;
    }
    
    @Override
    public String toString(){
        return area + county;
    }
}
