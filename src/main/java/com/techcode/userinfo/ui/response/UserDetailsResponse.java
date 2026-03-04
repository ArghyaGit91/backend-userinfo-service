package com.techcode.userinfo.ui.response;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.techcode.userinfo.dto.UserDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDetailsResponse extends BaseUIResponse{

    @JsonProperty("user")
    UserDTO userDTO;

    private List<UserDTO> userList = new ArrayList<>();

}
