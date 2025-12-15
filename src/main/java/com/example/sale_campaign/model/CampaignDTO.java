package com.example.sale_campaign.model;
import java.time.LocalDate;
import java.util.List;


public class CampaignDTO {
    String title;
    LocalDate startDate;
    LocalDate endDate;

    List<CampaignDiscountDTO> campaignDiscountsDTO;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public List<CampaignDiscountDTO> getCampaignDiscountsDTO() {
        return campaignDiscountsDTO;
    }

    public void setCampaignDiscountsDTO(List<CampaignDiscountDTO> campaignDiscountsDTO) {
        this.campaignDiscountsDTO = campaignDiscountsDTO;
    }
}
