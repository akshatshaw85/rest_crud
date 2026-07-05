package com.polu.restCrud.Service;

import com.polu.restCrud.module.product;
import com.polu.restCrud.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo prod;
    public List<product>  getProduct(){
        return prod.findAll();
    }
    public product getById(int id){
        return prod.findById(id).orElse(new product(0,"nothing",0));
    }
    public void addIt(product p){
        prod.save(p);
    }
    public void deleteIt(int id){
        prod.deleteById(id);
    }
    public void updateIt(product p) {
        prod.save(p);
    }

}
