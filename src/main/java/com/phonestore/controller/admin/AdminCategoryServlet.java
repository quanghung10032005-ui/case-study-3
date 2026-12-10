package com.phonestore.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet quan tri danh muc/hang dien thoai (duoc bao ve boi {@code AuthFilter} voi quyen ADMIN).
 * <p>
 * Nhiệm vụ: Hien thi danh sach danh muc ({@code /WEB-INF/views/admin/category-list.jsp})
 * va xu ly cac thao tac them, sua, xoa danh muc.
 * </p>
 */
@WebServlet(name = "AdminCategoryServlet", urlPatterns = {"/admin/categories"})
public class AdminCategoryServlet extends HttpServlet {

    /**
     * Xu ly yeu cau GET de hien thi danh sach danh muc cho quan tri vien.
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
     * Xu ly yeu cau POST de them moi, cap nhat hoac xoa danh muc dien thoai.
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
