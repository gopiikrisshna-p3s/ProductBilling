package com.example.ProductBilling.Repository;

import com.example.ProductBilling.Model.Billings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillingRepository extends JpaRepository<Billings, Long> {
}
