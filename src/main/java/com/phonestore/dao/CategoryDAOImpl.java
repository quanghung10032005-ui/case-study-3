package com.phonestore.dao;

import com.phonestore.model.entity.Category;
import java.util.List;

/**
 * Lop cai dat {@link CategoryDAO} su dung JDBC thuan thao tac voi bang {@code categories}.
 * <p>
 * Nhiệm vụ: Thuc thi cac truy van CRUD danh muc dien thoai thong qua {@code PreparedStatement}.
 * </p>
 */
public class CategoryDAOImpl implements CategoryDAO {

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Category> findAll() {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Category findById(int id) {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean insert(Category category) {
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean update(Category category) {
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean delete(int id) {
        return false;
    }
}
