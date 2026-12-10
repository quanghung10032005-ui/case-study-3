package com.phonestore.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet dieu khien trang danh sach san pham phia khach hang.
 * <p>
 * Nhiệm vụ: Nhan tham so tim kiem, loc theo danh muc/hang, sap xep va phan trang,
 * sau do chuyen du lieu sang {@code /WEB-INF/views/client/product-list.jsp}.
 * </p>
 */
@WebServlet(name = "ProductListServlet", urlPatterns = {"/products"})
public class ProductListServlet extends HttpServlet {

    /**
     * Xu ly yeu cau GET de hien thi danh sach san pham co tim kiem, loc va phan trang.
     *
     * @param req  yeu cau HTTP tu trinh duyet
     * @param resp phan hoi HTTP tra ve trinh duyet
     * @throws ServletException neu xay ra loi Servlet
     * @throws IOException      neu xay ra loi vao/ra
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    }
}
