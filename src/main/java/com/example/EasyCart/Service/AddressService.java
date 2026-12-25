
package com.example.EasyCart.Service;
import com.example.EasyCart.DTO.AddressRequestDTO;
import com.example.EasyCart.DTO.AddressResponseDTO;
import com.example.EasyCart.DTO.AddressUpdateRequestDTO;
import java.util.List;
public interface AddressService {
    AddressResponseDTO createAddress(AddressRequestDTO addressRequestDTO);
    List<AddressResponseDTO> getAllAddresses();
    AddressResponseDTO getAddressById(Long addressId);
    List<AddressResponseDTO> getAddressesByUserId(Long userId);
    AddressResponseDTO updateAddress(Long addressId, AddressUpdateRequestDTO addressUpdateRequestDTO);
    void deleteAddress(Long addressId);
}
