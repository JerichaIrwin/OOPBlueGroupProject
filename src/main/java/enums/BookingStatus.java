/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package enums;

/**
 *@author Jericha
 * shows whether a booking is pending, accepted, declined or cancelled
 */
public enum BookingStatus {
    PENDING("Pending"),
    ACCEPTED("Accepted"),
    DECLINED("Declined"),
    CANCELLED("Cancelled");  
    
    private final String bookingStatus;
    
    BookingStatus(String bookingStatus){
        this.bookingStatus = bookingStatus;
    }
    
    @Override
    public String toString(){
        return bookingStatus;
    }
}
