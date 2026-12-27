package com.fitsphere.controller;


import com.fitsphere.dto.RegisterRequest;
import com.fitsphere.dto.UserResponse;
import com.fitsphere.entities.User;
import com.fitsphere.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public UserResponse createUser(@RequestBody RegisterRequest request){
        return  userService.register(request);
    }

}
