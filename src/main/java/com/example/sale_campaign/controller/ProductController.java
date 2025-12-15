package com.example.sale_campaign.controller;

import com.example.sale_campaign.model.Product;
import com.example.sale_campaign.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("product")
public class ProductController {
    @Autowired
    ProductService productService;

    @PostMapping("add-products")
    public ResponseEntity<?> addProducts(@RequestBody List<Product> productsList){
        return productService.addProducts(productsList);
    }

    @GetMapping("get-products")
    public ResponseEntity<?> getProducts( @RequestParam(value = "pageNo", defaultValue = "3", required = false) int pageNo,
                                          @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize){
        return productService.getProducts(pageNo,pageSize);
    }
}
