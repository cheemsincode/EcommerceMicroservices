package com.example.user_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    private  String id;
    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private AddressDTO address;

}
