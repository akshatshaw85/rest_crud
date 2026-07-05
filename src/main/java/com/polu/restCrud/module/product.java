package com.polu.restCrud.module;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class product {
    @Id
    int id;
    String p_name;
    int p_price;


    public  product(){
    }
    public product(int id,String name,int price){
        this.id = id;
        this.p_name = name;
        this.p_price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getP_name() {
        return p_name;
    }

    public void setP_name(String p_name) {
        this.p_name = p_name;
    }

    public int getP_price() {
        return p_price;
    }

    public void setP_price(int p_price) {
        this.p_price = p_price;
    }
    @Override
    public String toString() {
        return "product{" +
                "id=" + id +
                ", p_name='" + p_name + '\'' +
                ", p_price=" + p_price +
                '}';
    }
}
