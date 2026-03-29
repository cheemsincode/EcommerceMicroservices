package com.example.user_service.dto;

import lombok.Data;

@Data
public class AddressDTO {

    private String city;
    private String street;
    private String state;
    private String zip;
    private String country;

}
