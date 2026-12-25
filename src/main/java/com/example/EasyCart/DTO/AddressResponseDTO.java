
package com.example.EasyCart.DTO;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class AddressResponseDTO {
    private Long addressId;
    private Long userId;
    private String userName;
    private String houseNumber;
    private String street;
    private String area;
    private String landmark;
    private String city;
    private String state;
    private String pincode;
    private String country;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
