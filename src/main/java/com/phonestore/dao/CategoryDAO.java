package com.phonestore.dao;

import com.phonestore.model.entity.Category;
import java.util.List;

/**
 * Interface DAO dinh nghia cac thao tac truy cap du lieu JDBC thuan voi bang {@code categories}.
 * <p>
 * Nhiệm vụ: Cung cap cac phuong thuc CRUD quan ly danh muc/hang dien thoai di dong.
 * </p>
 */
public interface CategoryDAO {

    /**
     * Lay danh sach toan bo danh muc dien thoai.
     *
     * @return danh sach {@link Category}
     */
    List<Category> findAll();

    /**
     * Tim kiem danh muc theo ma dinh danh.
     *
     * @param id ma danh muc
     * @return doi tuong {@link Category} neu ton tai, nguoc lai {@code null}
     */
    Category findById(int id);

    /**
     * Them moi mot danh muc vao bang {@code categories}.
     *
     * @param category doi tuong danh muc can them
     * @return {@code true} neu them thanh cong, nguoc lai {@code false}
     */
    boolean insert(Category category);

    /**
     * Cap nhat thong tin danh muc trong bang {@code categories}.
     *
     * @param category doi tuong danh muc chua thong tin moi
     * @return {@code true} neu cap nhat thanh cong, nguoc lai {@code false}
     */
    boolean update(Category category);

    /**
     * Xoa danh muc theo ma dinh danh.
     *
     * @param id ma danh muc can xoa
     * @return {@code true} neu xoa thanh cong, nguoc lai {@code false}
     */
    boolean delete(int id);
}
