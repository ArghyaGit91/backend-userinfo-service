package com.techcode.userinfo.bl;

import com.google.gson.Gson;
import com.techcode.userinfo.dto.UserDTO;
import com.techcode.userinfo.entity.UserEntity;
import com.techcode.userinfo.mapper.UserMapper;
import com.techcode.userinfo.service.UserService;
import com.techcode.userinfo.ui.response.BaseUIResponse;
import com.techcode.userinfo.ui.response.UserDetailsResponse;
import com.techcode.userinfo.ui.response.UserResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Slf4j
@RefreshScope
public class UserBL {

    @Autowired
    private UserService userService;

    @Autowired
    private UserMapper userMapper;

    public BaseUIResponse addUser(UserDTO userDTO) {

        UserEntity userEntity = userService.addUser(
                userMapper.mapUserDtoToUserEntity(userDTO)
        );
        UserResponse userResponse = new UserResponse();
        if (userEntity!= null){
            userResponse.setUserId(userEntity.getUserId());
        }

        return userResponse;
    }

    public UserDetailsResponse fetchUserById(String userId) {
        Optional<UserEntity> user = userService.fetchUserById(userId);
        UserDTO userDTO = null;
        if (user.isPresent()) {
            Gson gson = new Gson();
            String json = gson.toJson(user.get());
            log.info("UserEntity: -{}",json);
            userDTO = userMapper.mapUserEntityToUserDTO(user.get());
        }
        UserDetailsResponse userDetailsResponse = new UserDetailsResponse();
        userDetailsResponse.setUserDTO(userDTO);
        return userDetailsResponse;
    }
}
