
package com.shoplite.service;

import com.shoplite.repository.UserRepository;
import com.shoplite.repository.jdbc.JdbcUserRepository;
import com.shoplite.model.User;

import java.util.Optional;

public class AuthService {
    private final UserRepository users = new JdbcUserRepository();

    public Optional<User> authenticate(String username, String password){
        return users.findByUsername(username).filter(u -> u.getPassword().equals(password));
    }
}
