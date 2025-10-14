package com.example;

import java.time.LocalDate;

public interface Perishable {

     void expirationDate();

     default void isExpired(){
        //Perishable: expose expirationDate() and a default isExpired() based on LocalDate.now().
        if (LocalDate.now()<expirationDate()){
            System.out.println("Your product has expired! ");
        }
    }
}
