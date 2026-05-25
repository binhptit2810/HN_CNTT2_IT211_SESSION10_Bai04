package com.attraction.session10_bai04.repository;

import com.attraction.session10_bai04.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}

