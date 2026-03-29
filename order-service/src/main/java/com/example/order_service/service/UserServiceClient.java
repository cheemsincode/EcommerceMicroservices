package com.example.order_service.service;

import com.example.order_service.dto.userdto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserServiceClient {

    private final RestTemplate restTemplate;
    private final String userServiceUrl =  "http://localhost:8083/api";

    public Optional<userdto> getUserById(String id){

        return Optional.ofNullable(restTemplate.getForObject(userServiceUrl+"/"+"users" + "/" + id,userdto.class));

    }

}
