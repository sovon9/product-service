package com.sovon9.product_service.controller;

import com.sovon9.product_service.entities.Product;
import com.sovon9.product_service.repository.ProductRepository;
import com.sovon9.product_service.util.GlobalUtil;
import com.sovon9.product_service.util.QueryBuilderUtil;
import org.springframework.data.domain.Limit;
import org.springframework.data.domain.ScrollPosition;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Window;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.query.ScrollSubrange;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class ProductGraphqlController {

    private final ProductRepository productRepository;

    public ProductGraphqlController(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }

    @QueryMapping("products")
    public Window<Product> products(ScrollSubrange subrange, @Argument Map<String, Object> where, @Argument Map<String, Object> order)
    {
        ScrollPosition position = subrange.position().orElse(ScrollPosition.offset());

        int limit = subrange.count().orElse(10);

        Sort.Direction direction = Sort.Direction.ASC;
        if(!subrange.forward())
        {
            direction = Sort.Direction.DESC;
        }
        Specification<Product>specification = QueryBuilderUtil.buildSpecification(where);
        Sort sort = QueryBuilderUtil.buildSort(order, "productId", direction);
        if(specification==null)
        {
            return productRepository.findBy(position ,Limit.of(limit), sort);
        }
        else
        {
            return productRepository.findBy(specification, q->q.limit(limit).sortBy(sort).scroll(position));
        }
    }

}
