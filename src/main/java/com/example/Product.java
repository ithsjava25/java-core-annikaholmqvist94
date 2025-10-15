package com.example;

import java.math.BigDecimal;
import java.util.UUID;

public abstract class Product {
//gemensamt för alla produkter
    private final UUID id;
    private final String name;
    private final Category category;
    private BigDecimal price;
//product lagrar de unika egenskaperna
    public Product( UUID id, String name, Category category, BigDecimal price){ //refererar till klassens fält ovan
        this.id=id;
        this.name=name;
        this.category=category;
        this.price=price;
    }

    public UUID uuid(){
        return this.id;
    }
    public String name(){
        return name;

    }
    public Category category(){
        return this.category;

    }

    public BigDecimal price(){
        return this.price;

    }

    public void price(BigDecimal price){
        this.price=price;
    }


    public abstract String productDetails();
    //Provide an abstract String productDetails() for polymorphism. //Implementeras av underklasserna
    // för att beskriva produkten på specifikt sätt




}
