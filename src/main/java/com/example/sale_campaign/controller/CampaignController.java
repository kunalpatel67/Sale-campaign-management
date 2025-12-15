package com.example.sale_campaign.controller;

import com.example.sale_campaign.model.CampaignDTO;
import com.example.sale_campaign.service.CampaignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("campaign")
public class CampaignController {
    @Autowired
    CampaignService campaignService;

    @PostMapping("add-campaign")
    public String add(@RequestBody CampaignDTO campaignDTO){
        return campaignService.add(campaignDTO);
    }


    // Manual Apply by campaignId
    @PostMapping("apply/{id}")
    public String apply(@PathVariable int id){
        return campaignService.applyCampaignManual(id);
    }

    @PostMapping("end/{id}")
    public String end(@PathVariable int id){
        return campaignService.endCampaignManual(id);
    }
}
