package com.app.ecom;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private long nextId=1L;

    private final UserService userService;
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
        return ResponseEntity.status(HttpStatus.OK).body(userService.fetchAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id){
        User user=userService.fetchUser(id);
        if(user!=null) {
            return ResponseEntity.status(HttpStatus.OK).body(userService.fetchUser(id));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PostMapping
    public ResponseEntity<String> crateuser(@RequestBody User user){
        user.setId(nextId++);
        userService.addUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("User added successfully!");
    }
    @PutMapping("/{id}")
     public ResponseEntity<String>updateUser(@RequestBody User updatedUser,@PathVariable Long id){
        boolean updated= userService.updateUser(updatedUser,id);
        if(updated){
            return ResponseEntity.status(HttpStatus.OK).body("user updated successfully!");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
     }

}
