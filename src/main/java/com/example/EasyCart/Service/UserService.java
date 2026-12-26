package com.example.EasyCart.Service;

import com.example.EasyCart.DTO.LoginRequestDTO;
import com.example.EasyCart.DTO.UserRequestDTO;
import com.example.EasyCart.DTO.UserResponseDTO;

import java.util.List;

public interface UserService {


    UserResponseDTO saveUser(UserRequestDTO userRequestDTO);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long userId);

    UserResponseDTO updateUser(Long userId, UserRequestDTO userRequestDTO);

    String deleteUser(Long userId);

    List<UserResponseDTO> searchUserByName(String name);

    String verifyUser(LoginRequestDTO loginRequestDTO);
}
