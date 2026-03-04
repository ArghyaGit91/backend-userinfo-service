package com.techcode.userinfo.service;

import com.techcode.userinfo.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.techcode.userinfo.repository.UserRepository;

import java.util.Optional;

@Service
public class UserService {


    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserEntity addUser(UserEntity userEntity) {
        return userRepository.saveAndFlush(userEntity);
    }

    public Optional<UserEntity> fetchUserById(String userId) {
        return userRepository.fetchUserById(userId);
    }
}
