package com.example.order_service.interserviceconfig;

import com.example.order_service.dto.userdto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(name = "user-service",url = "http://localhost:8083/api")
public interface UserFeignClient {

    @GetMapping("/users/{id}")
    public Optional<userdto> getUserById(@PathVariable("id") String id);
}
