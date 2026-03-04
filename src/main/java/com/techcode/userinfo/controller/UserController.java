package com.techcode.userinfo.controller;


import com.techcode.userinfo.bl.UserBL;
import com.techcode.userinfo.dto.UserDTO;
import com.techcode.userinfo.ui.response.BaseUIResponse;
import com.techcode.userinfo.ui.response.UserDetailsResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserBL userBL;

    @PostMapping(value = "/api/addUser", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<BaseUIResponse> saveRestaurantInDB(@RequestBody @Valid UserDTO userDTO){

        BaseUIResponse response = userBL.addUser(userDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping(value = "/api/fetchUser/{userId}",produces = "application/json")
    public ResponseEntity<UserDetailsResponse> getRestaurantById(@PathVariable("userId") String userId){

        UserDetailsResponse userDetailsResponse = userBL.fetchUserById(userId);

        return new ResponseEntity<>(userDetailsResponse, HttpStatus.OK);
    }
}
