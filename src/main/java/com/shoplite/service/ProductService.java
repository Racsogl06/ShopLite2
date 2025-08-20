
package com.shoplite.service;

import com.shoplite.repository.ProductRepository;
import com.shoplite.repository.jdbc.JdbcProductRepository;
import com.shoplite.model.Product;
import java.util.*;

public class ProductService {
    private final ProductRepository repo = new JdbcProductRepository();

    public long count(){ return repo.count(); }
    public List<Product> findAll(int page, int size){ return repo.findAll(page, size); }
    public Optional<Product> findById(Long id){ return repo.findById(id); }
    public void create(Product p){ repo.create(p); }
    public void update(Product p){ repo.update(p); }
    public void delete(Long id){ repo.delete(id); }
}
