package com.first.Controller;

import com.first.entity.User;
import com.first.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/users")
@RestController
public class UserColtroller {
    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAll() {
        return userService.getAll();
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody User user) {
        userService.saveEntry(user);
        return  new ResponseEntity<>(HttpStatus.BAD_REQUEST);
     }

    @PutMapping("/{userName}")
    private ResponseEntity<?> updateUser(@RequestBody User user,@PathVariable String userName) {


        User userInDb = userService.findByUserName(userName);
        if(userInDb!= null){
            userInDb.setUserName(user.getUserName());
            userInDb.setUserPassword(user.getUserPassword());
            userService.saveEntry(userInDb);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
