package com.learning.jpa.repository;

import com.learning.jpa.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdersRepository extends JpaRepository<Orders,Integer> {
    Orders findByOrderTrackingNumber(String trackingNo);
}
