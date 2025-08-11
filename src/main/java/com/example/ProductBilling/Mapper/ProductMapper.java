package com.example.ProductBilling.Mapper;

import com.example.ProductBilling.Dto.ProductRequestDto;
import com.example.ProductBilling.Dto.ProductResponseDto;
import com.example.ProductBilling.Model.Products;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public Products toEntity(ProductRequestDto productRequestDto) {
        Products product = new Products();
        product.setProductName(productRequestDto.getProductName());
        product.setPrice(productRequestDto.getPrice());
        return product;
    }

    public ProductResponseDto toDto(Products products){
        return new ProductResponseDto(
                products.getProductName(),
                products.getPrice()
        );
    }
}
