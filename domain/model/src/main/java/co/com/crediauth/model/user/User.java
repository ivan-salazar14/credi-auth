package co.com.crediauth.model.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigInteger;
import java.util.Date;

/**
 * Domain entity representing a User in the system.
 * This is the core domain model that contains the business logic and state.
 */
@Getter
@Setter
@Builder(toBuilder = true)
@AllArgsConstructor
public class User {
    private BigInteger id;
    private String name;
    private String email;
    private String password;  // Should be properly hashed
    private Date datebirth;
    private String phone;
    private String address;
    private Double salaryBase;

    // Business methods can be added here
    public boolean isEligibleForLoan() {
        // Example business logic
        return salaryBase != null && salaryBase > 1000000;
    }
}
