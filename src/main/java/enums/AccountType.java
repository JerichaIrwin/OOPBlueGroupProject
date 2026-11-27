/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package enums;

/**
 * @author Jericha
 *  Shows whether an account is active or inactive (closed by admin/reported)
 */
public enum AccountType {
    ACTIVE("Active"),
    CLOSED("Closed");
    
    private final String accountType;
    
    AccountType(String accountType){
        this.accountType = accountType;
    }
    
    @Override
    public String toString(){
        return accountType;
    }
}
