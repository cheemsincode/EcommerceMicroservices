package com.example.user_service.repository;

//import com.ecommerce.user.model.User;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.apache.catalina.User;
import com.example.user_service.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    Logger log = LoggerFactory.getLogger(UserRepository.class);


    Optional<User> findByEmailOrPhone(String email, String phone);
}
