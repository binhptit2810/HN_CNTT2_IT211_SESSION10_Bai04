package com.attraction.session10_bai04.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ApplyPromotionRequest {
    @NotNull(message = "orderId is required")
    private Long orderId;

    @NotBlank(message = "promoCode is required")
    private String promoCode;

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getPromoCode() {
        return promoCode;
    }

    public void setPromoCode(String promoCode) {
        this.promoCode = promoCode;
    }
}

