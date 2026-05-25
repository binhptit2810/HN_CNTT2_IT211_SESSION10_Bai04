package com.attraction.session10_bai04.service;

import com.attraction.session10_bai04.dto.ApplyPromotionRequest;
import com.attraction.session10_bai04.dto.CreatePromotionRequest;
import com.attraction.session10_bai04.entity.Order;
import com.attraction.session10_bai04.entity.Promotion;
import com.attraction.session10_bai04.exception.BusinessException;
import com.attraction.session10_bai04.repository.OrderRepository;
import com.attraction.session10_bai04.repository.PromotionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PromotionService {
    private static final String PROMO_INVALID = "PROMO_INVALID";

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    public PromotionService(PromotionRepository promotionRepository, OrderRepository orderRepository) {
        this.promotionRepository = promotionRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public Promotion createPromotion(CreatePromotionRequest request) {
        Promotion promotion = new Promotion();
        promotion.setCode(request.getCode());
        promotion.setDiscountPercent(request.getDiscountPercent());
        promotion.setIsActive(request.getIsActive());
        return promotionRepository.save(promotion);
    }

    @Transactional
    public Order applyPromotion(ApplyPromotionRequest request) {
        String promoCode = request.getPromoCode();
        if ("EXPIRED".equalsIgnoreCase(promoCode)) {
            throw new BusinessException(PROMO_INVALID, "Promo code expired or inactive");
        }
        if ("CRASH".equalsIgnoreCase(promoCode)) {
            throw new NullPointerException("Simulated crash");
        }

        Promotion promotion = promotionRepository.findByCode(promoCode)
                .orElseThrow(() -> new BusinessException(PROMO_INVALID, "Promo code does not exist"));
        if (Boolean.FALSE.equals(promotion.getIsActive())) {
            throw new BusinessException(PROMO_INVALID, "Promo code expired or inactive");
        }

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new BusinessException(PROMO_INVALID, "Order not found"));

        double discountAmount = order.getTotalAmount() * promotion.getDiscountPercent() / 100.0;
        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(order.getTotalAmount() - discountAmount);
        return orderRepository.save(order);
    }
}

