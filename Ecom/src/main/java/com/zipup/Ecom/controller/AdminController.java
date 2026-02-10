package com.zipup.Ecom.controller;

import com.zipup.Ecom.model.User;
import com.zipup.Ecom.repo.Userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private Userrepo repo;

    @GetMapping("/")
    public String s(){
        return "hello";
    }

    @PostMapping("/add")
    public ResponseEntity<String> addUSer(@RequestBody User user){
        try{
            repo.save(user);

        }catch (Exception e){
            return ResponseEntity.ok("e"+e.getMessage());
        }
        return ResponseEntity.ok("User saved");

    }
}
