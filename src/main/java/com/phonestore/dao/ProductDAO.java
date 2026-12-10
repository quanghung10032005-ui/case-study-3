package com.phonestore.dao;

import com.phonestore.model.entity.Product;
import java.sql.Connection;
import java.util.List;

/**
 * Interface DAO dinh nghia cac thao tac truy cap du lieu JDBC thuan voi bang {@code products}.
 * <p>
 * Nhiệm vụ: Cung cap cac phuong thuc CRUD san pham, tim kiem, loc theo danh muc, sap xep,
 * phan trang va cap nhat ton kho trong giao dich (transaction).
 * </p>
 */
public interface ProductDAO {

    /**
     * Lay danh sach toan bo san pham dien thoai.
     *
     * @return danh sach {@link Product}
     */
    List<Product> findAll();

    /**
     * Tim kiem, loc theo danh muc, sap xep va phan trang danh sach san pham.
     *
     * @param keyword    tu khoa tim kiem theo ten san pham (co the {@code null})
     * @param categoryId ma danh muc can loc (co the {@code null})
     * @param sortBy     tieu chi sap xep (vi du: gia tang/giam, moi nhat)
     * @param page       so trang hien tai (bat dau tu 1)
     * @param pageSize   so luong san pham tren moi trang
     * @return danh sach {@link Product} thoa man dieu kien
     */
    List<Product> findByFilterAndPage(String keyword, Integer categoryId, String sortBy, int page, int pageSize);

    /**
     * Dem tong so san pham thoa man dieu kien tim kiem/loc de tinh tong so trang.
     *
     * @param keyword    tu khoa tim kiem (co the {@code null})
     * @param categoryId ma danh muc (co the {@code null})
     * @return tong so ban ghi phu hop
     */
    int countByFilter(String keyword, Integer categoryId);

    /**
     * Lay danh sach san pham noi bat hoac moi nhat de hien thi tren trang chu.
     *
     * @param limit so luong san pham toi da can lay
     * @return danh sach {@link Product}
     */
    List<Product> findFeatured(int limit);

    /**
     * Tim kiem san pham theo ma dinh danh.
     *
     * @param id ma san pham
     * @return doi tuong {@link Product} neu ton tai, nguoc lai {@code null}
     */
    Product findById(int id);

    /**
     * Them moi mot san pham vao bang {@code products}.
     *
     * @param product doi tuong san pham can them
     * @return {@code true} neu them thanh cong, nguoc lai {@code false}
     */
    boolean insert(Product product);

    /**
     * Cap nhat thong tin san pham trong bang {@code products}.
     *
     * @param product doi tuong san pham chua thong tin cap nhat
     * @return {@code true} neu cap nhat thanh cong, nguoc lai {@code false}
     */
    boolean update(Product product);

    /**
     * Cap nhat so luong ton kho cua san pham trong cung mot JDBC transaction dat hang.
     *
     * @param conn          ket noi JDBC dang thuoc transaction
     * @param productId     ma san pham can tru/cong ton kho
     * @param quantityDelta do lech so luong can cap nhat
     * @return {@code true} neu cap nhat thanh cong, nguoc lai {@code false}
     */
    boolean updateStock(Connection conn, int productId, int quantityDelta);

    /**
     * Xoa san pham theo ma dinh danh.
     *
     * @param id ma san pham can xoa
     * @return {@code true} neu xoa thanh cong, nguoc lai {@code false}
     */
    boolean delete(int id);
}
