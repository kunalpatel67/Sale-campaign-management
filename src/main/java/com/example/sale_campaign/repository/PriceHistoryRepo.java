package com.example.sale_campaign.repository;

import com.example.sale_campaign.model.PriceHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface PriceHistoryRepo extends JpaRepository<PriceHistory,Integer> {
    @Query(value ="select * from history where p_id=?1 order by h_id desc limit 1",nativeQuery = true)
    PriceHistory getLastApplied(int pId);
}
