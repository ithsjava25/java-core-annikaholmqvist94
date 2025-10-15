package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class FoodProduct extends Product implements Perishable, Shippable{

    private final LocalDate expirationDate;
    private final BigDecimal weightKg;

    //final så de blir immutable!

    //konstruktor för att komma åt dem:
    public FoodProduct(UUID id,String name, Category category, BigDecimal price, LocalDate expirationDate, BigDecimal weightKg){
        if(price.compareTo(BigDecimal.ZERO)<0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }

        if(weightKg.compareTo(BigDecimal.ZERO)<0) {
            throw new IllegalArgumentException("Weight cannot be negative.");
        }

        super(id, name, category,price);

        this.expirationDate=expirationDate;
        this.weightKg=weightKg;



    }
    @Override
    public LocalDate expirationDate() {
        return this.expirationDate;
    }
    @Override
    public BigDecimal calculateShippingCost() {
        // Formel: weight * 50
        BigDecimal rate = new BigDecimal("50.00");
        return this.weightKg.multiply(rate);

    }

    @Override
    public double weight() {
        // Returnera vikten som double, enligt Shippable-gränssnittet
        return this.weightKg.doubleValue();
    }


    public String productDetails(){
        //productDetails() should look like: "Food: Milk, Expires: 2025-12-24".
        return String.format("Food: %s, Expires: %s",
                this.name(),
                this.expirationDate.toString());
    }


}
