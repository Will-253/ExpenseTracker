package com.project.personalexpensetracker.Services;

import com.project.personalexpensetracker.Exceptions.UsernameAlreadyExistsException;
import com.project.personalexpensetracker.Models.Users;
import com.project.personalexpensetracker.Repository.UserRegistrationRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserRegistrationService {

    UserRegistrationRepository registrationRepository;
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public UserRegistrationService(UserRegistrationRepository registrationRepository) {
        this.registrationRepository = registrationRepository;
    }

    public void addUser(Users user) throws UsernameAlreadyExistsException {

        if (registrationRepository.existsByUsername(user.getUsername())){
            throw new UsernameAlreadyExistsException("Username already exists");
        }
        user.setPassword(encoder.encode(user.getPassword()));
        user.setConfirmPassword(encoder.encode(user.getConfirmPassword()));
        registrationRepository.save(user);
    }

    public Users findByUsername(String username) {
        return registrationRepository.findByUsername(username);
    }
}
