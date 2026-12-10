package com.phonestore.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet dieu khien trang chu cua cua hang dien thoai di dong.
 * <p>
 * Nhiệm vụ: Tai danh sach danh muc va san pham noi bat, sau do chuyen tiep sang trang {@code /WEB-INF/views/client/home.jsp}.
 * </p>
 */
@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {

    /**
     * Xu ly yeu cau GET de hien thi trang chu cua hang.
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
