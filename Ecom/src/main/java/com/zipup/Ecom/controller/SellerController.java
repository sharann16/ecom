package com.zipup.Ecom.controller;

import com.zipup.Ecom.model.Product;
import com.zipup.Ecom.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/s")
public class SellerController {

    @Autowired
    private ProductRepo prepo;


    @PostMapping("/add/product")
    public ResponseEntity<String> addProduct(@RequestPart("product") Product product, @RequestPart("image") MultipartFile image){
        int count=prepo.findAll().size();
        product.setPID(count+1);
        try {
            String uploadDirectory="uploads/image";
            File dir=new File(uploadDirectory);
            if(!dir.exists()){
                dir.mkdirs();
            }

            String filename=System.currentTimeMillis()+"_"+image.getOriginalFilename();

            Path filepath= Paths.get(uploadDirectory,filename);

            Files.write(filepath,image.getBytes());

            product.setImage(uploadDirectory+filename);

            prepo.save(product);
            return ResponseEntity.ok("success");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
