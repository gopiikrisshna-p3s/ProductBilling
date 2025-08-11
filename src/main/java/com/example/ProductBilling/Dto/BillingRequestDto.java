package com.example.ProductBilling.Dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BillingRequestDto {
    private List<Long> productIds;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
}
