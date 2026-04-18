package com.sovon9.product_service.controller;


import com.sovon9.product_service.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService)
    {
        this.productService = productService;
    }

    @GetMapping("/v1/products/{id}")
    public ResponseEntity<?> getProductData(@PathVariable("id") Long id)
    {
        if(id==null || id==0)
        {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(productService.getProduct(id));
    }
}
