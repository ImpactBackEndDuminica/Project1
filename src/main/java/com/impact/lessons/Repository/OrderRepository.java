package com.impact.lessons.Repository;

import com.impact.lessons.Entity.Order;
import com.impact.lessons.Enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserId(Long UserId);

    List<Order> findByStatus(OrderStatus status);

    List<Order> findByUserIdAndStatus(Long UserId, OrderStatus status);

    Optional<Order> findByIdAndUserId(Long orderId, Long userId);



}
