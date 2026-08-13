package com.ubiqon.erplite.persistence.jpa.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ubiqon.erplite.persistence.jpa.entities.OrderProductEntity;

public interface OrderProductRepository extends JpaRepository<OrderProductEntity,UUID>{

}
