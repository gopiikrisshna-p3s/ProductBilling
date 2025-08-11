package com.example.ProductBilling.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Billings {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_Id", referencedColumnName = "id")
    private Customers customers;

    @ManyToMany
    @JoinTable(name = "billing_products",
                joinColumns = @JoinColumn(name = "billing_id"),
                inverseJoinColumns = @JoinColumn(name = "product_id"))
    private List<Products> products = new ArrayList<>();
}
