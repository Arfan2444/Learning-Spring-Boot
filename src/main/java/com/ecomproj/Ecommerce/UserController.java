package com.ecomproj.Ecommerce;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private Long idCounter = 1L;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUser(){
        return new ResponseEntity<>(userService.fetchUsers(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id){
        return userService.fetchUser(id)
                .map(ResponseEntity :: ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<String> createUser( @RequestBody User user){
        user.setId(idCounter++);
        userService.addUser(user);
        return ResponseEntity.ok("User Added Successfully.");
    }

    @PutMapping("/{id}")
    public  ResponseEntity<String> updateUser(@PathVariable Long id,@RequestBody User updateduser ){
        boolean updated = userService.updateUser(id, updateduser);
        if(updated){
            return ResponseEntity.ok("User updated Successfully");
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }
}
