package com.example.sale_campaign.model;

public class Pid_discountDTO {
    Integer products_p_id;
    Double  discount;

    public Pid_discountDTO(Integer products_p_id, Double discount) {
        this.products_p_id = products_p_id;
        this.discount = discount;
    }

    public Integer getProducts_p_id() {
        return products_p_id;
    }

    public void setProducts_p_id(Integer products_p_id) {
        this.products_p_id = products_p_id;
    }

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }
}
