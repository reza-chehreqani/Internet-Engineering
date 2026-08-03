package com.articlesharing.dto.request;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UpdateContactRequest {

    @Email(message = "Email format is invalid")
    private String email;

    @Pattern(regexp = "^\\+?[1-9]\\d{7,14}$", message = "Phone number format is invalid")
    private String phoneNumber;

    @AssertTrue(message = "Either an email or a phone number is required")
    public boolean isContactProvided() {
        return (email != null && !email.isBlank()) || (phoneNumber != null && !phoneNumber.isBlank());
    }
}
