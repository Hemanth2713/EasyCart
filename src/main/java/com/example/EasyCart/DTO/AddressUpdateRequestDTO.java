
package com.example.EasyCart.DTO;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class AddressUpdateRequestDTO {
    @NotBlank(message = "House Number is Required")
    private String houseNumber;
    @NotBlank(message = "Street is Required")
    private String street;
    @NotBlank(message = "Area is Required")
    private String area;
    private String landmark;
    @NotBlank(message = "City is Required")
    private String city;
    @NotBlank(message = "State is Required")
    private String state;
    @NotBlank(message = "Pincode is Required")
    private String pincode;
    @NotBlank(message = "Country is Required")
    private String country;
}
