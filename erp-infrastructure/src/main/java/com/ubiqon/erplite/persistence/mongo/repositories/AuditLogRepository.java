package com.ubiqon.erplite.persistence.mongo.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.ubiqon.erplite.persistence.mongo.documents.AuditLogDocument;

public interface AuditLogRepository extends MongoRepository<AuditLogDocument,String>{

}
