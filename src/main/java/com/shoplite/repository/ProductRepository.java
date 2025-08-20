
package com.shoplite.repository;

import com.shoplite.model.Product;
import java.util.*;

public interface ProductRepository {
    long count();
    List<Product> findAll(int page, int size);
    Optional<Product> findById(Long id);
    void create(Product p);
    void update(Product p);
    void delete(Long id);
}
