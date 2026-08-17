package org.example.libraryjwtapplication.service;

import org.example.libraryjwtapplication.entity.user;
import org.example.libraryjwtapplication.repository.userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class userservice {

        @Autowired
        private userrepository userRepository;

        @Autowired
        private PasswordEncoder passwordEncoder;

        public user register(user User) {
            User.setPassword(passwordEncoder.encode(User.getPassword()));
            return userRepository.save(User);
        }
}