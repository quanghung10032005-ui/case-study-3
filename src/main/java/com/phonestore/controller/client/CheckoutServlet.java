package com.phonestore.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet xu ly quy trinh thanh toan va dat hang (duoc bao ve boi {@code AuthFilter}).
 * <p>
 * Nhiệm vụ: Hien thi trang xac nhan thong tin giao hang va phuong thuc thanh toan (COD / cho thanh toan QR)
 * tai {@code /WEB-INF/views/client/checkout.jsp}, dong thoi goi {@code OrderService} tao don hang trong transaction.
 * </p>
 */
@WebServlet(name = "CheckoutServlet", urlPatterns = {"/checkout"})
public class CheckoutServlet extends HttpServlet {

    /**
     * Xu ly yeu cau GET de hien thi bieu mau thanh toan va tom tat gio hang.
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
     * Xu ly yeu cau POST de xac nhan dat hang, khoi tao trang thai thanh toan COD/QR va xoa gio hang.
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
