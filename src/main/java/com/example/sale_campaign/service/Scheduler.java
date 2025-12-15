package com.example.sale_campaign.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class Scheduler {

    @Autowired
    private CampaignService campaignService;

    // Run every day at 12:01 AM → Start eligible campaigns automatically
    @Scheduled(cron = "0 1 0 * * ?")
    public void startCampaignScheduler() {
        System.out.println("🔄 Scheduler Running: Checking campaigns to START...");

        // Example: iterate all campaigns starting today
        // This assumes CampaignRepo method returns list of campaign IDs for today
        try {
            var campaignIds = campaignService.getCampaignRepo().findCurrntDateId();
            for (Integer id : campaignIds) {
                String result = campaignService.applyCampaignManual(id);
                System.out.println("Campaign ID " + id + " applied: " + result);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Run every day at 11:59 PM → End campaigns whose endDate passed
    @Scheduled(cron = "0 59 23 * * ?")
    public void endCampaignScheduler() {
        System.out.println("🔄 Scheduler Running: Checking campaigns to END...");

        try {
            var campaignIds = campaignService.getCampaignRepo().findEnddateCid();
            for (Integer id : campaignIds) {
                String result = campaignService.endCampaignManual(id);
                System.out.println("Campaign ID " + id + " ended: " + result);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
