package com.example.sale_campaign.service;

import com.example.sale_campaign.model.*;
import com.example.sale_campaign.repository.CampaignDiscountRepo;
import com.example.sale_campaign.repository.CampaignRepo;
import com.example.sale_campaign.repository.PriceHistoryRepo;
import com.example.sale_campaign.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class CampaignService {
    @Autowired
    CampaignRepo campaignRepo;

    @Autowired
    CampaignDiscountRepo campaignDiscountRepo;

    @Autowired
    ProductRepo productRepo;

    @Autowired
    PriceHistoryRepo historyRepo;


    public String add(CampaignDTO campaignDTO) {
        try{
            Campaign campaign = new Campaign();
            campaign.setTitle(campaignDTO.getTitle());
            campaign.setStartDate(campaignDTO.getStartDate());
            campaign.setEndDate(campaignDTO.getEndDate());

            campaignRepo.save(campaign);
            List<CampaignDiscountDTO> campaignDiscountDTOS = campaignDTO.getCampaignDiscountsDTO();
            List<CampaignDiscount> campaignDiscounts = new ArrayList<>();

            for(CampaignDiscountDTO c:campaignDiscountDTOS) {
                Product products = productRepo.findById(c.getpId()).get();
                CampaignDiscount campaignDiscount = new CampaignDiscount();
                campaignDiscount.setDiscount(c.getDiscount());
                campaignDiscount.setCampaign(campaign);
                campaignDiscount.setProducts(products);
                campaignDiscounts.add(campaignDiscount);
            }
            campaignDiscountRepo.saveAll(campaignDiscounts);
        }catch (Exception e){

        }


        return "Successful";
    }


    public String applyCampaignManual(int campaignId) {
        try {
            // 1. Fetch campaign discounts
            List<Object[]> list = campaignDiscountRepo.findpid_discounts(campaignId);

            if(list.isEmpty()){
                return "No products linked with this campaign";
            }

            int applied = 0;

            for(Object[] obj : list){
                int pid = (int) obj[0];
                double discountPercent = (double) obj[1];

                // 2. Product load
                Product p = productRepo.findById(pid).orElse(null);
                if(p == null) continue;

                // 3. Prevent double apply
                int check = campaignDiscountRepo.alreadyAppliedToday(pid);
                if(check > 0) continue;

                // 4. Calculate new price
                double discAmt = p.getCurrentPrice() * (discountPercent / 100);
                double newPrice = p.getCurrentPrice() - discAmt;

                // Update product
                p.setDiscount(p.getDiscount() + discAmt);
                p.setCurrentPrice(newPrice);
                productRepo.save(p);

                // Insert in history
                PriceHistory h = new PriceHistory();
                h.setProducts(p);
                h.setPrice(newPrice);
                h.setDiscount(discAmt);
                h.setDate(LocalDate.now());
                historyRepo.save(h);

                applied++;
            }

            return applied + " products discounted successfully";

        } catch (Exception e) {
            return e.getMessage();
        }
    }


    // ----------------------------
    // END CAMPAIGN MANUAL
    // ----------------------------
    public String endCampaignManual(int campaignId){
        try{
            Campaign cmp = campaignRepo.findById(campaignId).orElse(null);
            if(cmp == null) return "Campaign not found";

            for(CampaignDiscount cd : cmp.getCampaignDiscounts()){

                Product p = cd.getProducts();

                PriceHistory h = historyRepo.getLastApplied(p.getpId());
                if(h == null) continue;

                // reverse
                p.setCurrentPrice(p.getCurrentPrice() + h.getDiscount());
                p.setDiscount(p.getDiscount() - h.getDiscount());
                productRepo.save(p);

                // new history entry
                PriceHistory nh = new PriceHistory();
                nh.setProducts(p);
                nh.setDate(LocalDate.now());
                nh.setPrice(p.getCurrentPrice());
                nh.setDiscount(p.getDiscount());
                historyRepo.save(nh);
            }

        }catch (Exception e){
            return e.getMessage();
        }

        return "Campaign ended and prices restored";
    }

    public CampaignRepo getCampaignRepo() {
        return this.campaignRepo;
    }

}
