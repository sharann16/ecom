package com.zipup.Ecom.controller;

import com.zipup.Ecom.model.User;
import com.zipup.Ecom.repo.Userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @Autowired
    private Userrepo urepo;

    @PostMapping("/")
    public ResponseEntity<String> add(@RequestBody User user){
        try{
            urepo.save(user);
            return ResponseEntity.ok("user addes");
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
