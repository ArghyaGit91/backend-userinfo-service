package com.techcode.userinfo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(length = 36)
    private String userId;
    private String userName;
    private String userPassword;
    private String address;
    private String city;

    @PrePersist
    public void generateId() {
        if (userId == null) {
            userId = UUID.randomUUID().toString();  // UUID as String
        }
    }
}
