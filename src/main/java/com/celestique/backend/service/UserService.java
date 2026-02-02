package com.celestique.backend.service;

import com.celestique.backend.entity.User;







public interface UserService {

    User register(User user);

    User login(String email, String password);
}