package com.example;

import java.math.BigDecimal;

public class ElectronicsProduct extends Product implements Shippable{

    int warrantyMonths;
    BigDecimal weight;

    if (warranty<0)
        throw new IllegalArgumentException ("Warranty months cannot be negative. ");
    //Validation: negative warranty -> IllegalArgumentException("Warranty months cannot be negative.").

    public void productDetails(){
        //productDetails() should look like: "Electronics: Laptop, Warranty: 24 months".
    }

    public void shippingRule(){
        //Shipping rule: base 79, add 49 if weight > 5.0 kg.
    }
}
