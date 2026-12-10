package com.phonestore.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet quan tri san pham dien thoai (duoc bao ve boi {@code AuthFilter} voi quyen ADMIN).
 * <p>
 * Nhiệm vụ: Hien thi danh sach san pham ({@code /WEB-INF/views/admin/product-list.jsp}),
 * bieu mau them/sua san pham ({@code /WEB-INF/views/admin/product-form.jsp}) va xu ly upload anh/CRUD san pham.
 * </p>
 */
@WebServlet(name = "AdminProductServlet", urlPatterns = {"/admin/products"})
public class AdminProductServlet extends HttpServlet {

    /**
     * Xu ly yeu cau GET de hien thi danh sach san pham hoac bieu mau them/sua san pham.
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
     * Xu ly yeu cau POST de them moi, cap nhat hoac xoa san pham dien thoai.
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
