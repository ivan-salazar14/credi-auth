package co.com.crediauth.api.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

/**
 * DTO for returning user data in responses
 */
public record userDto(
    Long id,
    String name,
    String email,
    String phone,
    String address,
    Double salaryBase,
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDate datebirth
) {
    // The record will automatically generate:
    // - Constructor
    // - Getters
    // - equals(), hashCode(), toString()
}
