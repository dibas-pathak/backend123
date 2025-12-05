package com.backend.backend.service;


import com.backend.backend.entity.Product;
import com.backend.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @CachePut(value = "product", key = "#id")
    public Product saveProduct(long id) {

        Product product = new Product();
        product.setName("Nooodle");
        product.setDescription("2ertgbfr");

        return productRepository.save(product);


    }

    @Cacheable(value = "product", key = "#id")
    public Product getProduct(long id) {

        return productRepository.findById(id).get();


    }

    @CacheEvict(value = "product", key = "#id")
    public void delProduct(Long id) {
        productRepository.deleteById(id);
    }
}
