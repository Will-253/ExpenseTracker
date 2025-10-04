package com.project.personalexpensetracker.Controllers;

import com.project.personalexpensetracker.Exceptions.UsernameAlreadyExistsException;
import com.project.personalexpensetracker.Models.Users;
import com.project.personalexpensetracker.Services.UserRegistrationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/auth")
public class UserRegistrationController {

    private final UserRegistrationService registrationService;

    public UserRegistrationController(UserRegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/register")
    public String registrationForm(Model model){
        model.addAttribute("user", new Users());
        model.addAttribute("errorMessage",null);
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") Users user, BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("errorMessage", "Please fill all the fields");
            return "register";
        }

        if (!user.getPassword().equals(user.getConfirmPassword())) {
            model.addAttribute("errorMessage", "Passwords do not match");
            return "register";
        }

        if(user.getUsername().isEmpty() || user.getPassword().isEmpty() || user.getConfirmPassword().isEmpty()){
            model.addAttribute("errorMessage", "Please fill all the fields");
            return "register";
        }

        try {
            registrationService.addUser(user);
        } catch (UsernameAlreadyExistsException e) {
            model.addAttribute("errorMessage", "Username already exists");
            return "register";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "An error occurred during registration");
        }


        model.addAttribute("successMessage", "Registration Successful");

        return "redirect:/api/auth/login";
    }

    @GetMapping("/login")
    public String loginForm(Model model){
        model.addAttribute("user", new Users());
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@Valid @ModelAttribute("user") Users user, BindingResult result, Model model) {
        if(result.hasErrors()){
            model.addAttribute("errorMessage", "Please fill all the fields");
            return "login";
        }

        return "redirect:/";
    }


}
