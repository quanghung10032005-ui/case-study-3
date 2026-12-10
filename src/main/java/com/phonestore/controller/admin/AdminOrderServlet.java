package com.phonestore.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet quan tri don hang va xac nhan thanh toan (duoc bao ve boi {@code AuthFilter} voi quyen ADMIN).
 * <p>
 * Nhiệm vụ: Hien thi danh sach don hang ({@code /WEB-INF/views/admin/order-list.jsp}),
 * chi tiet don hang ({@code /WEB-INF/views/admin/order-detail.jsp}), cap nhat trang thai don hang
 * va xac nhan trang thai thanh toan QR.
 * </p>
 */
@WebServlet(name = "AdminOrderServlet", urlPatterns = {"/admin/orders"})
public class AdminOrderServlet extends HttpServlet {

    /**
     * Xu ly yeu cau GET de hien thi danh sach don hang hoac chi tiet mot don hang cu the.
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
     * Xu ly yeu cau POST de cap nhat trang thai don hang hoac trang thai thanh toan QR/COD.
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
