
package com.example.EasyCart.ServiceImplementation;
import com.example.EasyCart.DTO.AddressRequestDTO;
import com.example.EasyCart.DTO.AddressResponseDTO;
import com.example.EasyCart.DTO.AddressUpdateRequestDTO;
import com.example.EasyCart.Exception.AddressNotFoundException;
import com.example.EasyCart.Exception.UserNotFoundException;
import com.example.EasyCart.Model.Address;
import com.example.EasyCart.Model.User;
import com.example.EasyCart.Repository.AddressRepository;
import com.example.EasyCart.Repository.UserRepository;
import com.example.EasyCart.Service.AddressService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Slf4j
@Service
public class AddressServiceImplementation implements AddressService {
    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Override
    @Transactional
    public AddressResponseDTO createAddress(AddressRequestDTO addressRequestDTO) {
        User user = userRepository.findById(addressRequestDTO.getUserId())
                .orElseThrow(() -> {
                    log.warn("Address creation failed. User not found with ID: {}", addressRequestDTO.getUserId());
                    return new UserNotFoundException("User not found with ID: " + addressRequestDTO.getUserId());
                });
        Address address = modelMapper.map(addressRequestDTO, Address.class);
        address.setAddressId(null);
        address.setUser(user);
        Address savedAddress = addressRepository.save(address);
        log.info("Address created successfully. Address ID: {}, User ID: {}", savedAddress.getAddressId(), user.getUserId());
        return convertToAddressResponseDTO(savedAddress);
    }
    @Override
    @Transactional(readOnly = true)
    public List<AddressResponseDTO> getAllAddresses() {
        log.info("Fetching all addresses");
        List<Address> addresses = addressRepository.findAll();
        log.info("Total addresses found: {}", addresses.size());
        return addresses.stream().map(this::convertToAddressResponseDTO).toList();
    }
    @Override
    @Transactional(readOnly = true)
    public AddressResponseDTO getAddressById(Long addressId) {
        log.info("Fetching address with ID: {}", addressId);
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> {
                    log.warn("Address not found with ID: {}", addressId);
                    return new AddressNotFoundException("Address not found with ID: " + addressId);
                });
        return convertToAddressResponseDTO(address);
    }
    @Override
    @Transactional(readOnly = true)
    public List<AddressResponseDTO> getAddressesByUserId(Long userId) {
        log.info("Fetching addresses for User ID: {}", userId);
        if (!userRepository.existsById(userId)) {
            log.warn("Address retrieval failed. User not found with ID: {}", userId);
            throw new UserNotFoundException("User not found with ID: " + userId);
        }
        List<Address> addresses = addressRepository.findByUser_UserId(userId);
        log.info("Total addresses found for User ID {}: {}", userId, addresses.size());
        return addresses.stream().map(this::convertToAddressResponseDTO).toList();
    }
    @Override
    @Transactional
    public AddressResponseDTO updateAddress(Long addressId, AddressUpdateRequestDTO addressUpdateRequestDTO) {
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> {
                    log.warn("Address update failed. Address not found with ID: {}", addressId);
                    return new AddressNotFoundException("Address not found with ID: " + addressId);
                });
        address.setHouseNumber(addressUpdateRequestDTO.getHouseNumber());
        address.setStreet(addressUpdateRequestDTO.getStreet());
        address.setArea(addressUpdateRequestDTO.getArea());
        address.setLandmark(addressUpdateRequestDTO.getLandmark());
        address.setCity(addressUpdateRequestDTO.getCity());
        address.setState(addressUpdateRequestDTO.getState());
        address.setPincode(addressUpdateRequestDTO.getPincode());
        address.setCountry(addressUpdateRequestDTO.getCountry());
        Address updatedAddress = addressRepository.save(address);
        log.info("Address updated successfully. Address ID: {}", updatedAddress.getAddressId());
        return convertToAddressResponseDTO(updatedAddress);
    }
    @Override
    @Transactional
    public void deleteAddress(Long addressId) {
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> {
                    log.warn("Address deletion failed. Address not found with ID: {}", addressId);
                    return new AddressNotFoundException("Address not found with ID: " + addressId);
                });
        addressRepository.delete(address);
        log.info("Address deleted successfully. Address ID: {}", addressId);
    }
    private AddressResponseDTO convertToAddressResponseDTO(Address address) {
        AddressResponseDTO addressResponseDTO = modelMapper.map(address, AddressResponseDTO.class);
        addressResponseDTO.setUserId(address.getUser().getUserId());
        addressResponseDTO.setUserName(address.getUser().getFirstName() + " " + address.getUser().getLastName());
        return addressResponseDTO;
    }
}
