package com.phonestore.model.service;

import com.phonestore.model.entity.Product;
import java.util.List;

/**
 * Lop cai dat {@link ProductService} xu ly nghiep vu san pham dien thoai.
 * <p>
 * Nhiệm vụ: Kiem tra hop le du lieu san pham va dieu phoi thao tac thong qua {@code ProductDAO}.
 * </p>
 */
public class ProductServiceImpl implements ProductService {

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Product> getAllProducts() {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Product> searchProducts(String keyword, Integer categoryId, String sortBy, int page, int pageSize) {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int countProducts(String keyword, Integer categoryId) {
        return 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Product> getFeaturedProducts(int limit) {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Product getProductById(int id) {
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean createProduct(Product product) {
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean updateProduct(Product product) {
        return false;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean deleteProduct(int id) {
        return false;
    }
}
