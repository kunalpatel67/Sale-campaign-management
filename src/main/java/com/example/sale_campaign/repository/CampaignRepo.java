package com.example.sale_campaign.repository;

import com.example.sale_campaign.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CampaignRepo extends JpaRepository<Campaign,Integer> {
    @Query(nativeQuery = true,value = "select c_id from campaign where start_date = CURRENT_DATE()")
    List<Integer> findCurrntDateId();


    @Query(nativeQuery = true,value = "select * from campaign where end_date = CURRENT_DATE()")
    List<Integer> findEnddateCid();
}
