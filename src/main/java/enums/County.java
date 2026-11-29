/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package enums;

/**
 * @author Owner
 *  Location by county for matching with a counsellor
 */
public enum County {
    ANTRIM("Antrim"),ARMAGH("Armagh"),CARLOW("Carlow"),CAVAN("Cavan"), CLARE("Clare"),
    CORK("Cork"), DERRY("Derry"), DONEGAL("Donegal"),DOWN("Down"),DUBLIN("Dublin"),
    FERMANAGH("Fermanagh"),GALWAY("Galway"),KERRY("Kerry"),KILDARE("Kildare"),
    KILKENNY("Kilkenny"),LAOIS("Laois"),LEITRIM("Leitrim"),LIMERICK("Limerick"),
    LONGFORD("Longford"),LOUTH("Louth"),MAYO("Mayo"),MEATH("Meath"),MONAGHAN("Monaghan"),
    OFFALY("Offaly"),ROSCOMMON("Roscommon"),SLIGO("Sligo"),TIPPERARY("Tipperary"),
    TYRONE("Tyrone"),WATERFORD("Waterford"),WESTMEATH("Westmeath"),WEXFORD("Wexford"),
    WICKLOW("Wicklow"), NO_PREFERENCE("No Preference");  
    
    private final String county;
    
    County(String county){
        this.county = county;
    }
    
    @Override
    public String toString(){
        return county;
    }
}
