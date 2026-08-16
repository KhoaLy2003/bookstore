package com.khoalnd.bookstore.controller;

import com.khoalnd.bookstore.dao.UserRepository;
import com.khoalnd.bookstore.entity.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/user")
public class UserController {

    private UserRepository userRepository;
    //private BCryptPasswordEncoder passwordEncoder;

    public UserController(UserRepository theUserRepository ) {

        userRepository = theUserRepository;
        //passwordEncoder = theBCryptPasswordEncoder;
    }

    @GetMapping("/login")
    public String showFormForLogin() {
        return "user/login-form";
    }

    @PostMapping("/authenticateUser")
    public String authenticateUser(@RequestParam("email") String email, @RequestParam("password") String password, Model model) {

        User user = userRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            return "redirect:/books/list";
        } else {
            //model.addAttribute("error", true);
            return "/user/login-form";
        }
    }
}
