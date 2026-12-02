package com.example.ecommerce.v5.Service;

import com.example.ecommerce.v5.Model.User;

public interface UserService_1 {
    User saveUser(User user);
    void deleteUser(Long id);
    User getUser(Long id);

}
