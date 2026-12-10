package com.phonestore.controller.client;

import com.phonestore.model.entity.User;
import com.phonestore.model.service.UserService;
import com.phonestore.model.service.UserServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/client/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        User user = new User();
        user.setUsername(req.getParameter("username"));
        user.setFull_name(req.getParameter("fullName"));
        user.setEmail(req.getParameter("email"));
        user.setPhone(req.getParameter("phone"));
        user.setAddress(req.getParameter("address"));
        user.setPassword(req.getParameter("password"));
        String confirmPassword = req.getParameter("confirmPassword");

        try {
            userService.register(user, confirmPassword);
            req.getSession().setAttribute("successMsg", "Đăng ký tài khoản thành công! Vui lòng đăng nhập.");
            resp.sendRedirect(req.getContextPath() + "/login");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("userInput", user);
            req.getRequestDispatcher("/WEB-INF/views/client/register.jsp").forward(req, resp);
        }
    }
}