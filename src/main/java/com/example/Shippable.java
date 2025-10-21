package com.example;

import java.math.BigDecimal;

public interface Shippable {
    //Shippable: expose calculateShippingCost()
    // and weight() (used by shipping optimizer in extra tests).
    /**
     * Beräknar fraktkostnaden produkten.
     * Kostnaden är specifik för varje produkttyp
     * @return Fraktkostnaden som BigDecimal
     */
     BigDecimal calculateShippingCost();
    /**
     * Exponerar produktens vikt.
     * @return Vikten i kilogram (kg) som double.
     */
     double weight();
}
