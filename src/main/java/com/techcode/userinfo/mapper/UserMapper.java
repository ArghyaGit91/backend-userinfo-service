package com.techcode.userinfo.mapper;


import com.techcode.userinfo.dto.UserDTO;
import com.techcode.userinfo.entity.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserEntity mapUserDtoToUserEntity(UserDTO userDTO);
    UserDTO mapUserEntityToUserDTO(UserEntity userEntity);
}