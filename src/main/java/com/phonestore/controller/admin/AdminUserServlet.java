package com.phonestore.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet quan tri tai khoan nguoi dung (duoc bao ve boi {@code AuthFilter} voi quyen ADMIN).
 * <p>
 * Nhiệm vụ: Hien thi danh sach nguoi dung ({@code /WEB-INF/views/admin/user-list.jsp})
 * va xu ly phan quyen hoac khoa/mo khoa tai khoan.
 * </p>
 */
@WebServlet(name = "AdminUserServlet", urlPatterns = {"/admin/users"})
public class AdminUserServlet extends HttpServlet {

    /**
     * Xu ly yeu cau GET de hien thi danh sach tai khoan nguoi dung trong he thong.
     *
     * @param req  yeu cau HTTP tu trinh duyet
     * @param resp phan hoi HTTP tra ve trinh duyet
     * @throws ServletException neu xay ra loi Servlet
     * @throws IOException      neu xay ra loi vao/ra
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    }

    /**
     * Xu ly yeu cau POST de cap nhat vai tro hoac khoa/mo khoa tai khoan nguoi dung.
     *
     * @param req  yeu cau HTTP tu trinh duyet
     * @param resp phan hoi HTTP tra ve trinh duyet
     * @throws ServletException neu xay ra loi Servlet
     * @throws IOException      neu xay ra loi vao/ra
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    }
}
