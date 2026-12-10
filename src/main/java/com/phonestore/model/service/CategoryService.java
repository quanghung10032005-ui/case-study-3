package com.phonestore.model.service;

import com.phonestore.model.entity.Category;
import java.util.List;

/**
 * Interface Service dinh nghia cac nghiep vu xu ly danh muc/hang dien thoai.
 * <p>
 * Nhiệm vụ: Kiem tra hop le va dieu phoi cac thao tac CRUD danh muc giua Controller va {@code CategoryDAO}.
 * </p>
 */
public interface CategoryService {

    /**
     * Lay danh sach toan bo danh muc dien thoai.
     *
     * @return danh sach {@link Category}
     */
    List<Category> getAllCategories();

    /**
     * Lay thong tin chi tiet danh muc theo ma dinh danh.
     *
     * @param id ma danh muc
     * @return doi tuong {@link Category} hoac {@code null}
     */
    Category getCategoryById(int id);

    /**
     * Tao moi mot danh muc dien thoai.
     *
     * @param category thong tin danh muc moi
     * @return {@code true} neu tao thanh cong, nguoc lai {@code false}
     */
    boolean createCategory(Category category);

    /**
     * Cap nhat thong tin danh muc hien co.
     *
     * @param category thong tin danh muc can cap nhat
     * @return {@code true} neu cap nhat thanh cong, nguoc lai {@code false}
     */
    boolean updateCategory(Category category);

    /**
     * Xoa danh muc theo ma dinh danh.
     *
     * @param id ma danh muc can xoa
     * @return {@code true} neu xoa thanh cong, nguoc lai {@code false}
     */
    boolean deleteCategory(int id);
}
