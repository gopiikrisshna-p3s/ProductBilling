package com.example.ProductBilling.Dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BillingResponseDto {
    private Long BillId;
    private Long customerId;
    private List<ProductResponseDto> products;
    private double totalPrice;

}
