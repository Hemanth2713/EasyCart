
package com.example.EasyCart.Controller;
import com.example.EasyCart.DTO.AddressRequestDTO;
import com.example.EasyCart.DTO.AddressResponseDTO;
import com.example.EasyCart.DTO.AddressUpdateRequestDTO;
import com.example.EasyCart.Service.AddressService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/addresses")
@Slf4j
public class AddressController {
    private final AddressService addressService;
    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }
    @PostMapping
    public ResponseEntity<AddressResponseDTO> createAddress(@Valid @RequestBody AddressRequestDTO addressRequestDTO) {
        log.info("Creating address for User ID: {}", addressRequestDTO.getUserId());
        AddressResponseDTO response = addressService.createAddress(addressRequestDTO);
        log.info("Address created successfully. Address ID: {}", response.getAddressId());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<AddressResponseDTO>> getAllAddresses() {
        log.info("Fetching all addresses");
        List<AddressResponseDTO> responses = addressService.getAllAddresses();
        log.info("Total addresses found: {}", responses.size());
        return ResponseEntity.ok(responses);
    }
    @GetMapping("/{addressId}")
    public ResponseEntity<AddressResponseDTO> getAddressById(@PathVariable Long addressId) {
        log.info("Fetching address with ID: {}", addressId);
        AddressResponseDTO response = addressService.getAddressById(addressId);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AddressResponseDTO>> getAddressesByUserId(@PathVariable Long userId) {
        log.info("Fetching addresses for User ID: {}", userId);
        List<AddressResponseDTO> responses = addressService.getAddressesByUserId(userId);
        log.info("Total addresses found for User ID {}: {}", userId, responses.size());
        return ResponseEntity.ok(responses);
    }
    @PutMapping("/{addressId}")
    public ResponseEntity<AddressResponseDTO> updateAddress(@PathVariable Long addressId, @Valid @RequestBody AddressUpdateRequestDTO addressUpdateRequestDTO) {
        log.info("Updating address with ID: {}", addressId);
        AddressResponseDTO response = addressService.updateAddress(addressId, addressUpdateRequestDTO);
        log.info("Address updated successfully. Address ID: {}", addressId);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{addressId}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Long addressId) {
        log.info("Deleting address with ID: {}", addressId);
        addressService.deleteAddress(addressId);
        log.info("Address deleted successfully. Address ID: {}", addressId);
        return ResponseEntity.noContent().build();
    }
}
