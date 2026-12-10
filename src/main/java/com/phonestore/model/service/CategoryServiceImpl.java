package com.phonestore.model.service;

import com.phonestore.model.entity.Category;
import java.util.List;

/**
 * Lop cai dat {@link CategoryService} xu ly nghiep vu quan ly danh muc dien thoai.
 * <p>
 * Nhiệm vụ: Dieu phoi nghiep vu CRUD danh muc thong qua {@code CategoryDAO}.
 * </p>
 */
public class CategoryServiceImpl implements CategoryService {

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Category> getAllCategories() {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Category getCategoryById(int id) {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean createCategory(Category category) {
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean updateCategory(Category category) {
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean deleteCategory(int id) {
        return false;
    }
}
