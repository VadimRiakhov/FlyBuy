package com.tms.controller;


import com.tms.model.dto.UserResponseDto;
import com.tms.service.UserService;
import com.tms.util.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers(){
        List<UserResponseDto> users = userService.getAllUsers().stream()
                .map(userMapper::mapFromUserToUserResponseDto)
                .toList();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

}
