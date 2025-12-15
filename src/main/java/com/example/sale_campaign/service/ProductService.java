package com.example.sale_campaign.service;

import com.example.sale_campaign.model.PageDTO;
import com.example.sale_campaign.model.PriceHistory;
import com.example.sale_campaign.model.Product;
import com.example.sale_campaign.repository.PriceHistoryRepo;
import com.example.sale_campaign.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    PriceHistoryRepo priceHistoryRepo;

    @Autowired
    ProductRepo productRepo;

    public ResponseEntity<?> addProducts(List<Product> productsList){

        List<PriceHistory> histories = new ArrayList<>();
        try{
            List<Product> list = productRepo.saveAll(productsList);
            for(Product p : list){
                PriceHistory history = new PriceHistory();
                history.setDate(LocalDate.parse("2024-08-08")); // set to current date this is set for testing
                history.setProducts(p);
                history.setPrice(p.getCurrentPrice());
                history.setDiscount(p.getDiscount());
                histories.add(history);
            }
            priceHistoryRepo.saveAll(histories);

        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>("Successful", HttpStatus.OK);
    }

    public ResponseEntity<?> getProducts(int pageNo, int pageSize) {
        PageDTO pagenation = new PageDTO();
        try{
            PageRequest pageable = PageRequest.of(pageNo - 1, pageSize);
            Page<Product> productsList = productRepo.findAll(pageable);
            if(productsList.isEmpty()){
                return new ResponseEntity<>("Page Not Fount",HttpStatus.NOT_FOUND);
            }
            pagenation.setProductsList(productsList.getContent());
            pagenation.setPage(pageNo);
            pagenation.setPageSize(pageSize);
            pagenation.setTotalPages(productsList.getTotalPages());
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(pagenation,HttpStatus.OK);
    }
}
