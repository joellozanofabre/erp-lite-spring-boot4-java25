package com.ubiqon.erplite.persistence.mongo.repositories;


import org.springframework.data.mongodb.repository.MongoRepository;
import com.ubiqon.erplite.persistence.mongo.documents.CatalogDocument;

public interface CatalogRepository extends MongoRepository<CatalogDocument, String>{

}
