/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package safety;

import java.time.LocalDate;
import java.time.Period;

/**
 * @author Jericha 
 * checks if a potential account holder is old enough (18 or over) to join the app community
 */
public class AgeVerification {

    private final int minimumAge;

    public AgeVerification(int minimumAge) {
        if (minimumAge < 18) {
            throw new IllegalArgumentException("Age cannot be lower than 18");
        }
        this.minimumAge = minimumAge;
    }

    public AgeVerification() {
        this(18);
    }

    public int getMinimumAge() {
        return minimumAge;
    }

    public boolean oldEnoughToJoin(LocalDate dateOfBirth) {
        if (dateOfBirth == null) {
            throw new IllegalArgumentException("Date of birth must be provided");
        }
        int age = Period.between(dateOfBirth, LocalDate.now()).getYears();
        return age >= minimumAge;
    }
}
