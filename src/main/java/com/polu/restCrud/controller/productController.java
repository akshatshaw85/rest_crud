package com.polu.restCrud.controller;

import com.polu.restCrud.Service.ProductService;
import com.polu.restCrud.module.product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class productController
{
    @Autowired
    ProductService serv;

    @GetMapping("/product")
    public List<product> getProducts(){
        return serv.getProduct();
    }
    @GetMapping("/product/{id}")
    public product GetbyId(@PathVariable  int id){
        return serv.getById(id);
    }
    @PostMapping ("/product")
    public void addIt(@RequestBody product p){
         serv.addIt(p);
    }
    @PutMapping("product")
    public void update(product p){
        serv.updateIt(p);
    }
    @DeleteMapping("product/{id}")
    public void delete(@PathVariable int id){
        serv.deleteIt(id);
    }


}
