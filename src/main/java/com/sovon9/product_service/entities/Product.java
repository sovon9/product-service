package com.sovon9.product_service.entities;

import com.sovon9.product_service.util.GlobalUtil;
import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product implements Node{

    @Transient
    private String id;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long productId;

    @Column(name = "prod_code")
    private String prodCode;

    @Column(name = "prod_description")
    private String prodDescription;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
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

    @PostLoad
    public void postLoad()
    {
        this.id = GlobalUtil.toGlobalId("Product", productId);
    }
}
