package com.example.UserService.services;

import com.example.UserService.entities.User;

import java.util.List;

public interface UserService {

     User create(User user);

     List<User> getAllUser();

     User getSingleUser(String userId);

     void delete(User user);

    User update(String id,User user);
}
