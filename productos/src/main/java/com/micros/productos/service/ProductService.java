package com.micros.productos.service;

import com.micros.productos.entity.Product;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;

public interface ProductService {

    List<Product> findAll();

    Page<Product> findPaginated(int page, int size, String sortBy, String direction);

    Product findById(Long id);

    Product create(Product product);

    Product update(Long id, Product product);

    Product patch(Long id, Map<String, Object> fields);

    void delete(Long id);
}
