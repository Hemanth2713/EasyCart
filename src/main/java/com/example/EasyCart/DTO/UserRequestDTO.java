
package com.example.EasyCart.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDTO {
    @NotBlank(message = "First Name is Required")
    private String firstName;
    private String lastName;
    @NotBlank(message = "Email is Required")
    @Email(message = "Invalid Email Format")
    private String email;
    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid Indian mobile number")
    private String mobileNo;
    @NotBlank(message = "Password is Required")
    private String password;
    private String confirmPassword;
}
