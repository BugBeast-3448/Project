package com.example.ecommerce.v5.Controller;

import com.example.ecommerce.v5.Model.User;
import com.example.ecommerce.v5.Repository.UserRepository;
import com.example.ecommerce.v5.Service.UserService;
import com.example.ecommerce.v5.Service.UserService_1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {



    @Autowired
    private UserService_1 userService;


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;


    @PostMapping
    public User createUser(@RequestBody User user) {
        if (user.getPassword() != null && !user.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return userRepository.save(user);
    }






//    @GetMapping("/{id}")
//    public User getUser(@PathVariable Long id) {
//
//        Optional<User> user = userRepository.findById(id);
//
//        if(user.isPresent()) {
//            return user.get();
//        } else {
//            throw new RuntimeException("User not found");
//        }
//
//    }





//    @GetMapping("/{id}")
//    public User getUser(@PathVariable Long id) {
//        return userService.getUser(id);
//
//    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id){

        User user = userService.getUser(id);
        return ResponseEntity.ok(user);

    }





//    @GetMapping("/{id}")
//    public User getUser(@PathVariable Long id) {
//
//        Optional<User> user = userRepository.findById(id);
//
//        if(user.isPresent()) {
//            return user.get();
//        } else {
//            throw new RuntimeException("User not found");
//        }
//    }










    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }







    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,
                           @RequestBody User user) {

        user.setId(id);
        return userService.saveUser(user);
    }









    //updatedd

//    // PUT method to update an existing user
//    @PutMapping("/{id}")
//    public User updateUser(@PathVariable Long id, @RequestBody User userDetails) {
//        Optional<User> optionalUser = userRepository.findById(id);
//        if (optionalUser.isPresent()) {
//            User existingUser = optionalUser.get();
//            existingUser.setName(userDetails.getName());
//            existingUser.setEmail(userDetails.getEmail());
//            return userRepository.save(existingUser);
//        } else {
//            throw new RuntimeException("User not found with id " + id);
//        }
//    }




//    // DELETE method to delete a user by id
//    @DeleteMapping("/{id}")
//    public String deleteUser(@PathVariable Long id) {
//        Optional<User> user = userRepository.findById(id);
//        if (user.isPresent()) {
//            userRepository.deleteById(id);
//            return "User with id " + id + " has been deleted";
//        } else {
//            throw new RuntimeException("User not found with id " + id);
//        }
//    }







}
