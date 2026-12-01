package com.app.ecom.controller;
import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.model.User;
import com.app.ecom.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        return ResponseEntity.status(HttpStatus.OK).body(userService.fetchAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id){
        UserResponse user=userService.fetchUser(id);
        if(user!=null) {
            return ResponseEntity.status(HttpStatus.OK).body(userService.fetchUser(id));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PostMapping
    public ResponseEntity<String> crateuser(@RequestBody UserRequest userRequest){
        userService.addUser(userRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body("User added successfully!");
    }
    @PutMapping("/{id}")
     public ResponseEntity<String>updateUser(@RequestBody UserRequest updatedUserRequest,@PathVariable Long id){
        boolean updated= userService.updateUser(updatedUserRequest,id);
        if(updated){
            return ResponseEntity.status(HttpStatus.OK).body("user updated successfully!");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
     }

}
