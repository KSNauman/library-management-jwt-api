package org.example.libraryjwtapplication.controller;

import org.example.libraryjwtapplication.dto.LoginRequest;
import org.example.libraryjwtapplication.dto.LoginResponse;
import org.example.libraryjwtapplication.entity.user;
import org.example.libraryjwtapplication.repository.userrepository;
import org.example.libraryjwtapplication.service.JWTservice;
import org.example.libraryjwtapplication.service.userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class Authcontroller {
        @Autowired
        private userservice userService;

        @Autowired
        private userrepository userrepo;

        @Autowired
        private PasswordEncoder passwordEncoder;

        @Autowired
        private JWTservice jwtservice;

        @PostMapping("/register")
        public user register(@RequestBody user User) {
            return userService.register(User);
        }

        @PostMapping("/login")
        public LoginResponse login(@RequestBody LoginRequest loginRequest) {
            user User=userrepo.findByUsername(loginRequest.getUsername());
            if(!passwordEncoder.matches(loginRequest.getPassword(),User.getPassword())) {
                throw new RuntimeException("Wrong password");
            }
            String token=jwtservice.generateToken(User.getUsername());
            return new LoginResponse(token);
        }
}
