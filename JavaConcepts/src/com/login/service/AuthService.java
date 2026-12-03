package com.login.service;

import com.login.entity.User;
import com.login.repository.UserRepository;

public class AuthService {
    // This service needs access to user store where all user info is present.
    UserRepository userRepository = new UserRepository();

    public boolean processLogin(String username, String password) {
        // fetch all users from User repository
        User[] users =  userRepository.getAllUsers();
        for(User user : users){
            if(user.getUsername().equals(username)  && user.getPassword().equals(password))
                return true;
        }
        return false;
    }
}
