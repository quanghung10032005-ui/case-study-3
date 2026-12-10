package com.phonestore.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet hien thi lich su don hang cua khach hang dang dang nhap (duoc bao ve boi {@code AuthFilter}).
 * <p>
 * Nhiệm vụ: Truy van danh sach don hang, trang thai giao hang va trang thai thanh toan QR/COD
 * cua nguoi dung hien tai de hien thi tai {@code /WEB-INF/views/client/my-orders.jsp}.
 * </p>
 */
@WebServlet(name = "MyOrdersServlet", urlPatterns = {"/my-orders"})
public class MyOrdersServlet extends HttpServlet {

    /**
     * Xu ly yeu cau GET de hien thi danh sach va chi tiet don hang cua khach hang hien tai.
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
     * Xu ly yeu cau POST (vi du: huy don hang dang cho xac nhan hoac xac nhan da chuyen khoan QR).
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
