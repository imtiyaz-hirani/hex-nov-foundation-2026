package com.login.repository;

import com.login.entity.User;
import com.login.enums.Role;

public class UserRepository {

    public User[] getAllUsers(){
        User u1 = new User(1,"harry", "harry@123", Role.LEARNER, true);
        User u2 = new User(2,"ronald", "ronald@123", Role.LEARNER, false);
        User u3 = new User(3,"albus", "albus@123", Role.INSTRUCTOR, true);
        User[] usersArry = new User[]{u1,u2,u3};
        return usersArry;
    }

}
