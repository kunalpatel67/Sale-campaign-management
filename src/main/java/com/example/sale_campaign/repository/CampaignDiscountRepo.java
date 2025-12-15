package com.example.sale_campaign.repository;

import com.example.sale_campaign.model.CampaignDiscount;
import com.example.sale_campaign.model.Pid_discountDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CampaignDiscountRepo extends JpaRepository<CampaignDiscount,Integer> {
    @Query(nativeQuery = true,value = "select products_p_id,discount from campaign_discount where campaign_c_id = ?1")
    List<Object[]> findpid_discounts(int cid);

    @Query(nativeQuery = true,
            value = """
                SELECT COUNT(*) FROM history
                WHERE p_id = ?1 AND date = CURDATE()
            """)
    int alreadyAppliedToday(int pId);
}
