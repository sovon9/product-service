package com.sovon9.product_service.dto;

import jakarta.persistence.Column;

public class ProductDto {
    private Long id;
    private String prodCode;
    private String prodDescription;

    public ProductDto(Long id, String prodCode, String prodDescription) {
        this.id = id;
        this.prodCode = prodCode;
        this.prodDescription = prodDescription;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProdCode() {
        return prodCode;
    }

    public void setProdCode(String prodCode) {
        this.prodCode = prodCode;
    }

    public String getProdDescription() {
        return prodDescription;
    }

    public void setProdDescription(String prodDescription) {
        this.prodDescription = prodDescription;
    }
}
