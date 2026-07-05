package com.polu.restCrud.repo;

import com.polu.restCrud.module.product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<product,Integer> {

}
