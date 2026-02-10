package com.zipup.Ecom.controller;

import com.zipup.Ecom.model.Product;
import com.zipup.Ecom.model.User;
import com.zipup.Ecom.repo.ProductRepo;
import com.zipup.Ecom.repo.Userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.HttpCookie;
import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin()
public class UserController {

    @Autowired
    private Userrepo repo;

    @Autowired
    private ProductRepo prepo;

    @GetMapping("/")
    public String s(){
        return "hello";
    }

    @GetMapping("/allproducts")
    public ResponseEntity<?>  allproducts(){
        List<Product> product=prepo.findAll();
        if(product.isEmpty()){
            return  ResponseEntity.status(HttpStatus.NO_CONTENT).body("No product found");
        }
        return  ResponseEntity.ok(product);
    }

}
