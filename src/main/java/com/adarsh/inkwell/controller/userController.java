package com.adarsh.inkwell.controller;


import com.adarsh.inkwell.Service.userService;
import com.adarsh.inkwell.entity.user;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class userController {

    @Autowired
    private userService userservice;

    @GetMapping
    public List<user> getAllUsers()
    {
        return userservice.getall();
    }
    @PostMapping
    public void createUser(@RequestBody user u)
    {
        userservice.saveEntry(u);
    }
    @PutMapping
    public ResponseEntity<?> updareUser(@RequestBody user u)
    {
       user userInDB = userservice.findByUserName(u.getUsername());
       if(userInDB != null)
       {
           userInDB.setUsername(u.getUsername());
           userInDB.setPassword(u.getPassword());
           userservice.saveEntry(userInDB);
           return new ResponseEntity<>(userInDB,HttpStatus.OK);
       }
       else return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

}
