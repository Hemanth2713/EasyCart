
package com.example.EasyCart.Controller;


import com.example.EasyCart.DTO.LoginRequestDTO;
import com.example.EasyCart.DTO.UserRequestDTO;
import com.example.EasyCart.DTO.UserResponseDTO;
import com.example.EasyCart.Service.UserService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
@Log4j2
public class UserController {
    @Autowired
    private UserService service;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> addUser(@RequestBody UserRequestDTO userRequestDTO) {
        log.info("Adding the User from the Controller");
        UserResponseDTO user = service.saveUser(userRequestDTO);
        log.info("User saved successfully confirming from Controller End.");
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public String getUser(@RequestBody LoginRequestDTO loginRequestDTO){
        return service.verifyUser(loginRequestDTO);
    }


    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        log.info("Fetching all users from the Controller");
        List<UserResponseDTO> users = service.getAllUsers();
        log.info("Successfully fetched all users. Total records: {}", users.size());
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long userId) {
        log.info("Fetching user details for ID: {}", userId);
        UserResponseDTO user = service.getUserById(userId);
        log.info("User details fetched successfully for ID: {}", userId);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long userId, @RequestBody UserRequestDTO userRequestDTO) {
        log.info("Updating user details for ID: {}", userId);
        UserResponseDTO user = service.updateUser(userId, userRequestDTO);
        log.info("User updated successfully for ID: {}", userId);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable Long userId) {
        log.info("Deleting user with ID: {}", userId);
        String message = service.deleteUser(userId);
        log.info("User deleted successfully with ID: {}", userId);
        return ResponseEntity.ok(message);
    }

    @GetMapping("/search")
    public ResponseEntity<List<UserResponseDTO>> searchUserByName(@RequestParam String name) {
        log.info("Searching users with name: {}", name);
        List<UserResponseDTO> users = service.searchUserByName(name);
        log.info("Search completed. Total users found: {}", users.size());
        return ResponseEntity.ok(users);
    }
}
