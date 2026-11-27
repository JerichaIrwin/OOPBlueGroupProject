/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package enums;

/**
 * @author Jericha
 * sets user profile visibility levels
 */
public enum Visibility {
    EVERYONE("Everyone"),
    FRIENDS("Friends"),
    PRIVATE("Private");  
    
    private final String visibility;
    
    Visibility(String visibility){
        this.visibility = visibility;
    }
    
    @Override
    public String toString(){
        return visibility;
    }
}
