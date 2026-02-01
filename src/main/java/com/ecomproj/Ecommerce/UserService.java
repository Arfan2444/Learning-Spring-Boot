package com.ecomproj.Ecommerce;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private List<User> userList = new ArrayList<>();


    public List<User> fetchUsers(){
        return userList;
    }

    public List<User> addUser( @RequestBody User user){
        userList.add(user);
        return userList;
    }

    public Optional<User> fetchUser(Long id) {
        return userList.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public boolean updateUser(Long id,User sentuser){
        return userList.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .map(existinguser ->{
                    existinguser.setFirstName(sentuser.getFirstName());
                    existinguser.setLastName(sentuser.getLastName());
                    return true;
                }).orElse(false);
    }
}
