package com.example.PracticeTwo.PracticeTwo.Repo;

import com.example.PracticeTwo.PracticeTwo.Entity.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<UserEntity,Long> {
}
