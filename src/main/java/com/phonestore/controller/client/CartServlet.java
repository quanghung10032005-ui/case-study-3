package com.phonestore.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet quan ly gio hang cua khach hang luu trong Session.
 * <p>
 * Nhiệm vụ: Hien thi gio hang ({@code /WEB-INF/views/client/cart.jsp}) va xu ly cac thao tac
 * them san pham, cap nhat so luong, xoa san pham khoi gio hang.
 * </p>
 */
@WebServlet(name = "CartServlet", urlPatterns = {"/cart"})
public class CartServlet extends HttpServlet {

    /**
     * Xu ly yeu cau GET de hien thi trang gio hang hien tai cua khach hang.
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
     * Xu ly yeu cau POST de them, cap nhat so luong hoac xoa san pham trong gio hang.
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
