package com.attraction.session10_bai04.controller;

import com.attraction.session10_bai04.dto.ApplyPromotionRequest;
import com.attraction.session10_bai04.dto.CreatePromotionRequest;
import com.attraction.session10_bai04.entity.Order;
import com.attraction.session10_bai04.entity.Promotion;
import com.attraction.session10_bai04.service.PromotionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/promo")
public class PromotionController {
    private final PromotionService promotionService;

    public PromotionController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @PostMapping
    public Promotion createPromotion(@Valid @RequestBody CreatePromotionRequest request) {
        return promotionService.createPromotion(request);
    }

    @PostMapping("/apply")
    public Order applyPromotion(@Valid @RequestBody ApplyPromotionRequest request) {
        return promotionService.applyPromotion(request);
    }
}

