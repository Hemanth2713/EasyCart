package com.example.EasyCart.Security;

import com.example.EasyCart.Exception.UserNotFoundException;
import com.example.EasyCart.Model.User;
import com.example.EasyCart.Repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class SecurityUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.warn("User not found with email : {}", email);
                    return new UserNotFoundException("ser not found with email : " + email);
                });

        return new SecurityUserDetails(user);
    }
}
