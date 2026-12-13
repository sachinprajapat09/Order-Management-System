package com.sachin.userservice.controller;

import com.sachin.userservice.dto.UserRequest;
import com.sachin.userservice.dto.UserResponse;
import com.sachin.userservice.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@AllArgsConstructor
public class UserController {

     private final UserService userService;


      //  Create tha user
    @PostMapping("/create")
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest userRequest){

         UserResponse response=    userService.createUser(userRequest);
           return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    //  all Student
    @GetMapping("/all/student")
    public ResponseEntity<List<UserResponse>> allUser(){
        return ResponseEntity.status(HttpStatus.OK).body(userService.findAll());
    }

    // user by id
    @GetMapping("/by/id/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable long id){
        return ResponseEntity.status(HttpStatus.OK).body(userService.findById(id));
    }

    // update
    @PostMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
          @PathVariable Long id, @Valid @RequestBody UserRequest userRequest){
        return ResponseEntity.status(HttpStatus.OK).body(userService.updateUser(id, userRequest));
    }
    //delet

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@Valid @PathVariable long id){
        return ResponseEntity.status(HttpStatus.OK).body(userService.deleteUser(id));

    }
}
