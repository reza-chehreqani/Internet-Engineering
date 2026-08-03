package com.articlesharing.dto.request;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignupRequest {

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Password is required")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,}$",
            message = "Password must be at least 6 characters long and include a lowercase letter, an uppercase letter, and a digit"
    )
    private String password;

    @Email(message = "Email format is invalid")
    private String email;

    @Pattern(regexp = "^\\+?[1-9]\\d{7,14}$", message = "Phone number format is invalid")
    private String phoneNumber;

    @AssertTrue(message = "Either an email or a phone number is required")
    public boolean isContactProvided() {
        return (email != null && !email.isBlank()) || (phoneNumber != null && !phoneNumber.isBlank());
    }
}
