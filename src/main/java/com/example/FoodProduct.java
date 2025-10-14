package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;

public class FoodProduct extends Product implements Perishable, Shippable{

    LocalDate expirationDate;
    BigDecimal weightKg;

    if(price<0)
        throw IllegalArgumentException("Price cannot be negative. ");

    if(weight<0)
        throw IllegalArgumentException("Weight cannot be negative. ");



    public void productDetails(){
        //productDetails() should look like: "Food: Milk, Expires: 2025-12-24".
    }

    public void shippingRule(){
        //Shipping rule: cost = weight * 50
    }

}
