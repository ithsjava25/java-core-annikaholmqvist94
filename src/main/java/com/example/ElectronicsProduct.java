package com.example;

import java.math.BigDecimal;
import java.util.UUID;

public class ElectronicsProduct extends Product implements Shippable{

    private final int warrantyMonths;
    private final BigDecimal weightKg;


    public ElectronicsProduct(UUID id, String name, Category category,
                              BigDecimal price, int warrantyMonths, BigDecimal weightKg){
        if (warrantyMonths<0) {
            throw new IllegalArgumentException("Warranty months cannot be negative. ");
        }

        //vi vill också validera vikten
        if(weightKg==null || weightKg.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Weight must not be null and not negative.");
        }

        super(id, name, category, price);

        this.warrantyMonths=warrantyMonths;
        this.weightKg=weightKg;

    }

    //Validation: negative warranty -> IllegalArgumentException("Warranty months cannot be negative.").

    public String productDetails(){
        //productDetails() should look like: "Electronics: Laptop, Warranty: 24 months".
        return String.format("Electronics: %s, Warranty %d months",
                this.name(),
                this.warrantyMonths);
    }

    @Override
    public BigDecimal calculateShippingCost() {
        return null;
    }

    @Override
    public double weight() {
        return 0;
    }

    //implementering av shippable
}
