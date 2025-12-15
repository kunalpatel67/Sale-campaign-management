package com.example.sale_campaign.repository;

import com.example.sale_campaign.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product,Integer> {
}
