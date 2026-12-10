package com.phonestore.model.service;

import com.phonestore.model.entity.User;

public interface UserService {

    User authenticate(String username, String plainPassword) throws Exception;

    void register(User user, String confirmPassword) throws Exception;
}
