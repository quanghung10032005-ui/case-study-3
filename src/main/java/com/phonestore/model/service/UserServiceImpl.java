package com.phonestore.model.service;

import com.phonestore.dao.UserDAO;
import com.phonestore.dao.UserDAOImpl;
import com.phonestore.model.entity.User;
import com.phonestore.util.PasswordUtil;

import java.util.List;

public class UserServiceImpl implements UserService {
    private final UserDAO userDAO = new UserDAOImpl();

    @Override
    public User authenticate(String username, String plainPassword) throws Exception {
        if (username == null || username.trim().isEmpty() || plainPassword == null || plainPassword.isEmpty()) {
            throw new Exception("Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!");
        }
        User user = userDAO.findByUsername(username.trim());
        if (user == null || !PasswordUtil.checkPassword(plainPassword, user.getPassword())) {
            throw new Exception("Tên đăng nhập hoặc mật khẩu không chính xác!");
        }
        if ("LOCKED".equalsIgnoreCase(user.getStatus())) {
            throw new Exception("Tài khoản của bạn đã bị khóa. Vui lòng liên hệ quản trị viên!");
        }
        return user;
    }

    @Override
    public void register(User user, String confirmPassword) throws Exception {
        String username = user.getUsername() != null ? user.getUsername().trim() : "";
        String fullName = user.getFull_name() != null ? user.getFull_name().trim() : "";
        String email = user.getEmail() != null ? user.getEmail().trim() : "";
        String phone = user.getPhone() != null ? user.getPhone().trim() : "";
        String address = user.getAddress() != null ? user.getAddress().trim() : "";

        if (!username.matches("^[a-zA-Z0-9_]{4,20}$")) {
            throw new Exception("Tên đăng nhập phải từ 4–20 ký tự, chỉ gồm chữ cái không dấu, số và dấu gạch dưới!");
        }
        if (userDAO.exitUsername(username)) {
            throw new Exception("Tên đăng nhập này đã tồn tại!");
        }
        if (fullName.isEmpty()) {
            throw new Exception("Họ và tên không được để trống!");
        }
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new Exception("Định dạng email không hợp lệ!");
        }
        if (userDAO.existsByEmail(email)) {
            throw new Exception("Email này đã được đăng ký cho tài khoản khác!");
        }
        if (!phone.matches("^0\\d{9,10}$")) {
            throw new Exception("Số điện thoại phải gồm 10–11 chữ số và bắt đầu bằng số 0!");
        }
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            throw new Exception("Mật khẩu phải có ít nhất 6 ký tự!");
        }
        if (!user.getPassword().equals(confirmPassword)) {
            throw new Exception("Mật khẩu xác nhận không khớp!");
        }

        user.setUsername(username);
        user.setFull_name(fullName);
        user.setEmail(email);
        user.setPhone(phone);
        user.setAddress(address);
        user.setPassword(PasswordUtil.hashPassword(user.getPassword()));
        user.setRole("CUSTOMER");
        user.setStatus("ACTIVE");

        if (!userDAO.insert(user)) {
            throw new Exception("Đăng ký thất bại do lỗi hệ thống, vui lòng thử lại!");
        }

    }

}
