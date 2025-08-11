package com.example.ProductBilling.Service;

import com.example.ProductBilling.Dto.BillingRequestDto;
import com.example.ProductBilling.Dto.BillingResponseDto;
import com.example.ProductBilling.Dto.ProductRequestDto;
import com.example.ProductBilling.Dto.ProductResponseDto;
import com.example.ProductBilling.Mapper.BillingMapper;
import com.example.ProductBilling.Mapper.ProductMapper;
import com.example.ProductBilling.Model.Billings;
import com.example.ProductBilling.Model.Customers;
import com.example.ProductBilling.Model.Products;
import com.example.ProductBilling.Repository.BillingRepository;
import com.example.ProductBilling.Repository.CustomerRepository;
import com.example.ProductBilling.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class BIllingService {

    @Autowired
    private BillingRepository billingRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private BillingMapper billingMapper;

    public Products addProduct(ProductRequestDto productRequestDto) {
        Products newProduct = productMapper.toEntity(productRequestDto);
        return productRepository.save(newProduct);
    }

    public List<Products> getAllProducts() {
        return productRepository.findAll();
    }

    public ProductResponseDto updateProduct(Long productId, ProductRequestDto productRequestDto) {
        Products existproducts = productRepository.findById(productId).orElseThrow();
        existproducts.setProductName(productRequestDto.getProductName());
        existproducts.setPrice(productRequestDto.getPrice());
        Products updateProduct = productRepository.save(existproducts);
        return  productMapper.toDto(updateProduct);
    }

    public void deleteProduct(Long productId) {
        productRepository.deleteById(productId);
    }

    public ProductResponseDto patchUpdateProduct(Long productId, Map<String, String> updates) {
        Products existproduct = productRepository.findById(productId).orElseThrow();
        updates.forEach((key, value) -> {
            switch (key) {
                case "productName":
                    existproduct.setProductName(value);
                    break;
                case "price":
                    existproduct.setPrice(Double.parseDouble(value));
                    break;
            }
        });
        return productMapper.toDto(productRepository.save(existproduct));
    }

    public BillingResponseDto addBilling(BillingRequestDto billingRequestDto) {
        Customers customers = new Customers();
        customers.setCustomerName(billingRequestDto.getCustomerName());
        customers.setCustomerEmail(billingRequestDto.getCustomerEmail());
        customers.setCustomerPhone(billingRequestDto.getCustomerPhone());
        customerRepository.save(customers);

        List<Products> productList = new ArrayList<>(productRepository.findAllById(billingRequestDto.getProductIds()));
        if(productList.isEmpty()){
            throw new RuntimeException("No products found");
        }
        Billings billings = billingMapper.toBillings(billingRequestDto, productList, customers);
        Billings savedbilling = billingRepository.save(billings);
        return billingMapper.toBillingResponseDto(savedbilling);

    }
}
