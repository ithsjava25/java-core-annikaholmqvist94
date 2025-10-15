package com.example;

import java.time.LocalDate;

public interface Perishable {

     LocalDate expirationDate();

     default boolean isExpired(){
        //Perishable: expose expirationDate() and a default isExpired() based on LocalDate.now().

         //produkten utgången om utgångsdatum expitationDate är före eller samma dag som dagens datum:
         return !expirationDate().isAfter(LocalDate.now());
         //return expirationDate().isBefore(LocalDate.now()) || expirationDate().isEqual(LocalDate.now());
    }
}
