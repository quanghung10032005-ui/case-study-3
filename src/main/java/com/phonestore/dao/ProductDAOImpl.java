package com.phonestore.dao;

import com.phonestore.model.entity.Product;
import java.sql.Connection;
import java.util.List;

/**
 * Lop cai dat {@link ProductDAO} su dung JDBC thuan thao tac voi bang {@code products}.
 * <p>
 * Nhiệm vụ: Thuc thi cac truy van CRUD, tim kiem, phan trang va cap nhat ton kho san pham dien thoai.
 * </p>
 */
public class ProductDAOImpl implements ProductDAO {

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Product> findAll() {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Product> findByFilterAndPage(String keyword, Integer categoryId, String sortBy, int page, int pageSize) {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int countByFilter(String keyword, Integer categoryId) {
        return 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Product> findFeatured(int limit) {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Product findById(int id) {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean insert(Product product) {
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean update(Product product) {
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean updateStock(Connection conn, int productId, int quantityDelta) {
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
