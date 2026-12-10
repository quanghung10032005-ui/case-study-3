package com.phonestore.dao;

import com.phonestore.model.entity.User;
import java.util.List;

public interface UserDAO {
    User findByUsername(String username);

    boolean exitUsername(String username);

    boolean existsByEmail(String email);

    boolean insert(User user);
    // List<User> findAll();
    // User findById(int id);
    // User findByEmail(String email);
    // boolean insert(User user);
    // boolean update(User user);
    // boolean updateRoleOrStatus(int userId, String role, boolean active);
    // boolean delete(int id);
}
