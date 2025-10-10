package com.project.personalexpensetracker.Services;

import com.project.personalexpensetracker.Models.Users;
import com.project.personalexpensetracker.Repository.UserRegistrationRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRegistrationRepository userRegistrationRepository;

    public CustomUserDetailsService(UserRegistrationRepository registrationRepository) {
        this.userRegistrationRepository = registrationRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = userRegistrationRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("Username not found");
        }
        return User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .build();
    }
}
