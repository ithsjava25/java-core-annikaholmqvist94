package com.example;

public interface Shippable {
    //Shippable: expose calculateShippingCost()
    // and weight() (used by shipping optimizer in extra tests).
     void calculateShippingCost();

     void weight();
}
