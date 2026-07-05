package com.spring.security.oauth2.controller;

import com.spring.security.oauth2.entity.User;
import com.spring.security.oauth2.model.UserDTO;
import com.spring.security.oauth2.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<UserDTO> createUser(@RequestBody User user) {
        User userObj = userRepository.save(user);
        UserDTO userDTO = new UserDTO();
        userDTO.setUsername(userObj.getUsername());
        userDTO.setEmail(userObj.getEmail());
        userDTO.setPassword(userObj.getPassword());
        return  new ResponseEntity<>(userDTO, HttpStatus.CREATED) ;
    }
}

