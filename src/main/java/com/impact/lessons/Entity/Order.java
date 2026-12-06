package com.impact.lessons.Entity;

import com.impact.lessons.Enums.OrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id" , nullable = false)
    private UserEntity user;

    @OneToOne
    @JoinColumn(name = "cart_id", nullable = false,unique = true)
    private Cart cart;

    @Enumerated(EnumType.STRING)
    private OrderStatus status= OrderStatus.PENDING;

    @Column(unique = false)
    private BigDecimal totalAmount;

    private LocalDateTime createdAt = LocalDateTime.now();
}
