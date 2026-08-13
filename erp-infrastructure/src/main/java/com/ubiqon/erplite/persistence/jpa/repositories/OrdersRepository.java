package com.ubiqon.erplite.persistence.jpa.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ubiqon.erplite.persistence.jpa.entities.OrdersEntity;

public interface OrdersRepository extends JpaRepository <OrdersEntity,UUID>{

}
