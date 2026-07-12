package com.example.user_service.model;


//import jakarta.persistence.*;
import com.example.user_service.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//import com.ecommerce.user.enums.UserRole;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Encrypted;
//import org.hibernate.annotations.CreationTimestamp;
//import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
//@Entity(name="User_Table")
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
public class User {

    @Id
//    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private String id;
//    @Column(name = "first_name")
    private String firstname;
    private String lastname;
    @Indexed(unique = true)
    private String email;
    @Indexed(unique = true)
    private String phone;
    private String password;
    private String roles = UserRole.CUSTOMER.toString();

    @CreationTimestamp
    private LocalDateTime created_at;
    @UpdateTimestamp
    private LocalDateTime updated_at;

//    this is basically having UniDirectional relatioship
//    @OneToOne(cascade = CascadeType.ALL , orphanRemoval = true)
//    @JoinColumn(name="address_id" , referencedColumnName = "addressId")
    private Address address;


}
