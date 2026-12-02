package com.example.ecommerce.v5.Service;

import com.example.ecommerce.v5.Exception.UserNotFoundException;
import com.example.ecommerce.v5.Model.User;
import com.example.ecommerce.v5.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService implements UserService_1 {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public User saveUser(User user) {
        if (user.getPassword() != null && !user.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return userRepository.save(user);
    }

    // public User getUser(Long id) {
    // return userRepository.findById(id).orElse(null);
    // }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public User getUser(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(
                        "User not found with id : " + id));

    }

}
