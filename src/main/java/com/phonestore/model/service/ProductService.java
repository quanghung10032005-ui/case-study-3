package com.phonestore.model.service;

import com.phonestore.model.entity.Product;
import java.util.List;

/**
 * Interface Service dinh nghia cac nghiep vu xu ly san pham dien thoai di dong.
 * <p>
 * Nhiệm vụ: Xu ly CRUD san pham, tim kiem, loc theo danh muc, sap xep, phan trang
 * va cung cap san pham noi bat cho trang chu.
 * </p>
 */
public interface ProductService {

    /**
     * Lay danh sach toan bo san pham dien thoai.
     *
     * @return danh sach {@link Product}
     */
    List<Product> getAllProducts();

    /**
     * Tim kiem, loc theo danh muc, sap xep va phan trang san pham.
     *
     * @param keyword    tu khoa tim kiem
     * @param categoryId ma danh muc can loc
     * @param sortBy     tieu chi sap xep
     * @param page       so trang hien tai
     * @param pageSize   so san pham moi trang
     * @return danh sach {@link Product} thuoc trang yeu cau
     */
    List<Product> searchProducts(String keyword, Integer categoryId, String sortBy, int page, int pageSize);

    /**
     * Dem tong so san pham phu hop voi dieu kien tim kiem/loc de phuc vu tinh toan phan trang.
     *
     * @param keyword    tu khoa tim kiem
     * @param categoryId ma danh muc
     * @return tong so san pham phu hop
     */
    int countProducts(String keyword, Integer categoryId);

    /**
     * Lay danh sach san pham noi bat hien thi o trang chu.
     *
     * @param limit so luong san pham can lay
     * @return danh sach {@link Product}
     */
    List<Product> getFeaturedProducts(int limit);

    /**
     * Lay thong tin chi tiet mot san pham theo ma dinh danh.
     *
     * @param id ma san pham
     * @return doi tuong {@link Product} hoac {@code null}
     */
    Product getProductById(int id);

    /**
     * Them moi mot san pham dien thoai.
     *
     * @param product thong tin san pham can them
     * @return {@code true} neu them thanh cong, nguoc lai {@code false}
     */
    boolean createProduct(Product product);

    /**
     * Cap nhat thong tin san pham dien thoai.
     *
     * @param product thong tin san pham can cap nhat
     * @return {@code true} neu cap nhat thanh cong, nguoc lai {@code false}
     */
    boolean updateProduct(Product product);

    /**
     * Xoa san pham theo ma dinh danh.
     *
     * @param id ma san pham can xoa
     * @return {@code true} neu xoa thanh cong, nguoc lai {@code false}
     */
    boolean deleteProduct(int id);
}
