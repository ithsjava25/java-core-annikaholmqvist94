package com.example;

import java.math.BigDecimal;
import java.util.UUID;

public abstract class Product (UUID id, String name, Category category, BigDecimal price){


    public int uuid(){
        return uuid();
    }
    public String name(){
        return name;

    }
    public Category category(){
        return category;

    }

    public BigDecimal price(){
        return price;

    }

    public void setPrice(BigDecimal price){
        this.price=price;
    }


    public abstract String productDetails();
    //Provide an abstract String productDetails() for polymorphism.




}
