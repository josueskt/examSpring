package com.micros.productos.service.impl;

import com.micros.productos.entity.Product;
import com.micros.productos.exception.ResourceNotFoundException;
import com.micros.productos.repository.ProductRepository;
import com.micros.productos.service.ProductService;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Page<Product> findPaginated(int page, int size, String sortBy, String direction) {
        Sort.Direction sortDirection = Sort.Direction.fromOptionalString(direction).orElse(Sort.Direction.ASC);
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        return productRepository.findAll(pageable);
    }

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    @Override
    public Product create(Product product) {
        validateBusinessRules(product);
        return productRepository.save(product);
    }

    @Override
    public Product update(Long id, Product product) {
        Product currentProduct = findById(id);
        currentProduct.setName(product.getName());
        currentProduct.setDescription(product.getDescription());
        currentProduct.setPrice(product.getPrice());
        currentProduct.setStock(product.getStock());
        validateBusinessRules(currentProduct);
        return productRepository.save(currentProduct);
    }

    @Override
    public Product patch(Long id, Map<String, Object> fields) {
        Product currentProduct = findById(id);

        if (fields.containsKey("name")) {
            Object name = fields.get("name");
            if (!(name instanceof String value) || value.trim().isEmpty()) {
                throw new IllegalArgumentException("Product name must not be blank");
            }
            currentProduct.setName(value.trim());
        }

        if (fields.containsKey("description")) {
            Object description = fields.get("description");
            if (!(description instanceof String value) || value.trim().isEmpty()) {
                throw new IllegalArgumentException("Product description must not be blank");
            }
            currentProduct.setDescription(value.trim());
        }

        if (fields.containsKey("price")) {
            BigDecimal price = parseBigDecimal(fields.get("price"), "price");
            if (price.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Product price must be greater than 0");
            }
            currentProduct.setPrice(price);
        }

        if (fields.containsKey("stock")) {
            Integer stock = parseInteger(fields.get("stock"), "stock");
            if (stock < 0) {
                throw new IllegalArgumentException("Product stock cannot be negative");
            }
            currentProduct.setStock(stock);
        }

        validateBusinessRules(currentProduct);
        return productRepository.save(currentProduct);
    }

    @Override
    public void delete(Long id) {
        Product product = findById(id);
        productRepository.delete(product);
    }

    private void validateBusinessRules(Product product) {
        if (product.getPrice() != null && product.getPrice().compareTo(new BigDecimal("0.01")) < 0) {
            throw new IllegalArgumentException("Product price must be at least 0.01");
        }
    }

    private BigDecimal parseBigDecimal(Object value, String fieldName) {
        try {
            if (value instanceof Number numberValue) {
                return BigDecimal.valueOf(numberValue.doubleValue());
            }
            return new BigDecimal(String.valueOf(value));
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid value for field '" + fieldName + "'");
        }
    }

    private Integer parseInteger(Object value, String fieldName) {
        try {
            if (value instanceof Number numberValue) {
                return numberValue.intValue();
            }
            return Integer.valueOf(String.valueOf(value));
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid value for field '" + fieldName + "'");
        }
    }
}
