package com.example.ProductBilling.Mapper;

import com.example.ProductBilling.Dto.BillingRequestDto;
import com.example.ProductBilling.Dto.BillingResponseDto;
import com.example.ProductBilling.Dto.ProductResponseDto;
import com.example.ProductBilling.Model.Billings;
import com.example.ProductBilling.Model.Customers;
import com.example.ProductBilling.Model.Products;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BillingMapper {

    @Autowired
    private ProductMapper productMapper;
    public Billings toBillings(BillingRequestDto billingRequestDto, List<Products> products, Customers customers) {
        return  Billings.builder()
                .customers(customers)
                .products(products)
                .build();
    }

    public BillingResponseDto toBillingResponseDto(Billings billings) {
        List<ProductResponseDto> productResponseDtos = billings.getProducts().stream().map(productMapper::toDto).toList();

        double totalPrice = productResponseDtos.stream().mapToDouble(ProductResponseDto::getPrice).sum();
        return BillingResponseDto.builder()
                .BillId(billings.getId())
                .customerId(billings.getCustomers().getId())
                .products(productResponseDtos)
                .totalPrice(totalPrice)
                .build();

    }
}
