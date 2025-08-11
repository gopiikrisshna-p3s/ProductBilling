package com.example.ProductBilling.Controller;

import com.example.ProductBilling.Dto.BillingRequestDto;
import com.example.ProductBilling.Dto.BillingResponseDto;
import com.example.ProductBilling.Dto.ProductRequestDto;
import com.example.ProductBilling.Dto.ProductResponseDto;
import com.example.ProductBilling.Mapper.BillingMapper;
import com.example.ProductBilling.Mapper.ProductMapper;
import com.example.ProductBilling.Model.Billings;
import com.example.ProductBilling.Model.Products;
import com.example.ProductBilling.Service.BIllingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class HomeController {
    @Autowired
    private BillingMapper billingMapper;
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private BIllingService billingService;

    @GetMapping("/product")
    public List<Products> getAllProducts() {
         return billingService.getAllProducts();
    }

    @PostMapping("/addproduct")
    public ProductResponseDto addProduct(@RequestBody ProductRequestDto productRequestDto) {
        Products products = billingService.addProduct(productRequestDto);
        return productMapper.toDto(products);
    }
    @PutMapping("/replace/{id}")
    public ProductResponseDto replaceProduct(@PathVariable Long id,@RequestBody ProductRequestDto productRequestDto) {
        return billingService.updateProduct(id,productRequestDto);
    }

    @PatchMapping("edit/{id}")
    public ProductResponseDto editProduct(@PathVariable Long id, @RequestBody Map<String, String> updatesRequestDto) {
        return billingService.patchUpdateProduct(id,updatesRequestDto);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        billingService.deleteProduct(id);
        return "delete successfully";
    }

    @PostMapping("/bill")
    public BillingResponseDto addBill(@RequestBody BillingRequestDto billingRequestDto) {
        return billingService.addBilling(billingRequestDto);
    }

}
