package com.ubiqon.erplite.persistence.jpa.repositories;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ubiqon.erplite.persistence.jpa.entities.ProductEntity;

//https://www.udemy.com/course/desarrollo-con-quarkus-docker-y-graalvm-el-futuro-de-java/learn/lecture/46391783#overview
//https://www.udemy.com/course/spring-security-6-desde-las-bases-hasta-oauth2-y-jwt/learn/lecture/39133300#overview
//https://www.udemy.com/course/microservicios-con-spring-cloud-y-spring-boot/learn/lecture/41955562#questions
//https://www.udemy.com/course/el-arte-de-spring-boot-aprende-de-forma-unica-y-revoluciona/learn/lecture/47014135#overview

public interface ProductRepository extends  JpaRepository<ProductEntity,UUID> {

}
