package com.sovon9.product_service.service;

import com.sovon9.product_service.dto.ProductDto;
import com.sovon9.product_service.entities.Product;
import com.sovon9.product_service.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {

    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductDto getProduct(Long id) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if(!optionalProduct.isPresent())
        {
            return null;
        }
        Product product = optionalProduct.get();
        ProductDto productDto = new ProductDto(product.getProductId(), product.getProdCode(), product.getProdDescription());
        return productDto;
    }
}
