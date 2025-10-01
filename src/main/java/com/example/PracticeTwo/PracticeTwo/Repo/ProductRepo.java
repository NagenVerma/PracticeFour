package com.example.PracticeTwo.PracticeTwo.Repo;

import com.example.PracticeTwo.PracticeTwo.Entity.ProductEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends MongoRepository<ProductEntity,Long> {
}
