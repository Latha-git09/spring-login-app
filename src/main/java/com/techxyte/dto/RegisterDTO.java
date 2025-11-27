package com.techxyte.dto;

import com.techxyte.validation.StrongPassword;
import com.techxyte.validation.StrongPasswordValidator;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterDTO {
    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email")
    private String email;

    @NotBlank(message = "Password is required")
    @StrongPassword
    private String password;

    @NotBlank(message = "Confirm password is required")
    private String confirmPassword;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^(\\(\\d{3}\\)\\s?|\\d{3}[.-]?\\d{3}[.-]?\\d{4})$", message = "Invalid phone number format")
    private String phoneNumber;
}
