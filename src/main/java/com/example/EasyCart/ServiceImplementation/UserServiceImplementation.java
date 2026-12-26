
package com.example.EasyCart.ServiceImplementation;

import com.example.EasyCart.DTO.LoginRequestDTO;
import com.example.EasyCart.DTO.UserRequestDTO;
import com.example.EasyCart.DTO.UserResponseDTO;
import com.example.EasyCart.Enum.UserStatus;
import com.example.EasyCart.Exception.PasswordMisMatchException;
import com.example.EasyCart.Exception.UserFoundException;
import com.example.EasyCart.Exception.UserNotFoundException;
import com.example.EasyCart.Model.User;
import com.example.EasyCart.Repository.UserRepository;
import com.example.EasyCart.Security.JWTService;
import com.example.EasyCart.Service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.parameters.P;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class UserServiceImplementation implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTService jwtService;

    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
    // Save User
    @Override
    public UserResponseDTO saveUser(UserRequestDTO userRequestDTO) {
        log.info("Saving the User in the Database");
        if (userRepository.existsByEmail(userRequestDTO.getEmail())) {
            log.warn("User already registered with email: {}", userRequestDTO.getEmail());
            throw new UserFoundException("User already registered with given email: " + userRequestDTO.getEmail());
        }
        User user = modelMapper.map(userRequestDTO, User.class);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        user.setUserStatus(UserStatus.ACTIVE);

        if(userRequestDTO.getPassword().equals(userRequestDTO.getConfirmPassword())){
            user.setPassword(encoder.encode(userRequestDTO.getPassword()));
        }
        else {
            throw new PasswordMisMatchException("Please enter the Correct Password");
        }

        User savedUser = userRepository.save(user);

        log.info("User saved successfully in Database. User ID: {}", savedUser.getUserId());

        return modelMapper.map(savedUser, UserResponseDTO.class);
    }

    // Get All Users
    @Override
    public List<UserResponseDTO> getAllUsers() {
        log.info("Fetching all the User Details from DB");

        List<UserResponseDTO> userResponseDTOS = userRepository.findAll()
                .stream()
                .map(user -> modelMapper.map(user, UserResponseDTO.class))
                .toList();

        // Corrected: Use size() instead of stream().count().
        log.info("The Total number of users available is: {}", userResponseDTOS.size());

        return userResponseDTOS;
    }

    // Get User By ID
    @Override
    public UserResponseDTO getUserById(Long userId) {
        log.info("Fetching User details for ID: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(
                        "User Not Found with the given User ID: " + userId
                ));

        log.info("User details fetched successfully for ID: {}", userId);

        return modelMapper.map(user, UserResponseDTO.class);
    }

    // Update User
    @Override
    public UserResponseDTO updateUser(Long userId, UserRequestDTO userRequestDTO) {
        log.info("Updating User details for ID: {}", userId);

        // Corrected: Fetch the User entity instead of UserResponseDTO.
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(
                        "User Not Found with the given User ID: " + userId
                ));

        // Update only the fields received in the request.
        user.setFirstName(userRequestDTO.getFirstName());
        user.setLastName(userRequestDTO.getLastName());
        user.setEmail(userRequestDTO.getEmail());
        user.setMobileNo(userRequestDTO.getMobileNo());

        // Corrected: Do not modify userId during an update.
        user.setUpdatedAt(LocalDateTime.now());

        User updatedUser = userRepository.save(user);

        log.info("User updated successfully for ID: {}", userId);

        return modelMapper.map(updatedUser, UserResponseDTO.class);
    }

    // Delete User
    @Override
    public String deleteUser(Long userId) {
        log.info("Deleting User with ID: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(
                        "User Not Found with the given User ID: " + userId
                ));

        userRepository.delete(user);

        log.info("User deleted successfully with ID: {}", userId);

        return "User deleted successfully with ID: " + userId;
    }

    // Search User By Name
    @Override
    public List<UserResponseDTO> searchUserByName(String name) {
        log.info("Searching Users with name: {}", name);

        List<UserResponseDTO> users = userRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name)
                .stream()
                .map(user -> modelMapper.map(user, UserResponseDTO.class))
                .toList();

        log.info("Search completed. Total users found: {}", users.size());

        return users;
    }

    @Override
    public String verifyUser(LoginRequestDTO loginRequestDTO) {
        Authentication authentication=
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                loginRequestDTO.getEmail(),loginRequestDTO.getPassword()));
        if (authentication.isAuthenticated()){
            return jwtService.generateToken(loginRequestDTO.getEmail());
        }
        else
            return "Failed";
    }


}
