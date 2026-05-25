package com.attraction.session10_bai04.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreatePromotionRequest {
    @NotBlank(message = "code is required")
    private String code;

    @NotNull(message = "discountPercent is required")
    @Min(value = 1, message = "discountPercent must be at least 1")
    @Max(value = 100, message = "discountPercent must be at most 100")
    private Integer discountPercent;

    @NotNull(message = "isActive is required")
    private Boolean isActive;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Integer getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Integer discountPercent) {
        this.discountPercent = discountPercent;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}

