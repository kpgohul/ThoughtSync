package com.thought_sync.Account.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserCreateRequest {

    private String firstName;
    private String lastName;
    @NotBlank(message = "User mail is required!")
    @Email(message = "User email should be in a correct format")
    private String email;
    @NotBlank(message = "User phoneNumber is required")
    @Size(min = 10, max = 10, message = "PhoneNumber should be 10 digits")
    private String phoneNumber;

}
