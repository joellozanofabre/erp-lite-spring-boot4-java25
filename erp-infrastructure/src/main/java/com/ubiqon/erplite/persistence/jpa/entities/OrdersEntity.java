package com.ubiqon.erplite.persistence.jpa.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Entity
@Table(
    name = "orders",
    schema = "public",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_orders_order_number", columnNames = "order_number")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class OrdersEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    @EqualsAndHashCode.Include
    private UUID id;

    @Column(name = "order_number", nullable = false, length = 50, unique = true)
    private String orderNumber;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Column(name = "customer_name", nullable = false, length = 200)
    private String customerName;

    @Column(name = "created_by", nullable = false, length = 100)
    private String createdBy;

    @Builder.Default
    @Column(name = "order_date", nullable = false)
    private LocalDateTime orderDate = LocalDateTime.now();

    @Builder.Default
    @Column(name = "status", nullable = false, length = 20)
    private String status = "PENDING";

    @Column(name = "total_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal totalAmount;

    @Builder.Default
    @Column(name = "currency", nullable = false, length = 3)
    private String currency = "USD";

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // Relación OneToMany con soporte para DELETE CASCADE (orphanRemoval)
    @Builder.Default
    @OneToMany(
        mappedBy = "order",
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    private List<OrderProductEntity> items = new ArrayList<>();

@PrePersist
    void prePersist() {
        LocalDateTime now = LocalDateTime.now();

        this.orderDate = Optional.ofNullable(this.orderDate).orElse(now);
        this.createdAt = Optional.ofNullable(this.createdAt).orElse(now);
        this.updatedAt = Optional.ofNullable(this.updatedAt).orElse(now);
        this.status    = Optional.ofNullable(this.status).orElse("PENDING");
        this.currency  = Optional.ofNullable(this.currency).orElse("USD");
    }

    // Métodos helper para mantener la consistencia bidireccional
    public void addOrderItem(OrderProductEntity item) {
        items.add(item);
        item.setOrder(this);
    }

    public void removeOrderItem(OrderProductEntity item) {
        items.remove(item);
        item.setOrder(null);
    }
}