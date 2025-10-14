package com.example;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

public class Warehouse {

    public void getInstance(String name){
        //getInstance(String name) returns the same instance per unique name.
    }

    public void addProduct(Product){
        if (product==null)
            throw IllegalArgumentException("Product cannot be null");

    }

    public void getProducts(){
        return;
        //getProducts(): return an unmodifiable copy.
    }

    public int getProductById(UUID id){
        return Optional;

        //getProductById(UUID): return Optional.
    }

    public void updateProductPrice(UUID id, BigDecimal price){
//updateProductPrice(UUID, BigDecimal): when not found, throw
// NoSuchElementException("Product not found with id: ").
// Also track changed products in getChangedProducts().
        if(id==null)
            throw new NoSuchElementException(" Product not found with id: ");
        Product product=getProductById(id).get();
        product.setPrice(price);


    }

    public void getChangedProducts(){



    }

    public List<Product> expiredProducts(){
        //expiredProducts(): return List that are expired.
        return warehouseProduct.stream()
                .filter(product->product instanceof Perishable)
                .filter(product->((Perishable)product).isExpired())
    }

    public List<Product> shippableProducts(){
        //shippableProducts(): return List from stored products.
        return warehouseProduct.stream()
                .filter(product->product instanceof Shippable)
    }

    public void remove(UUID){
        //remove(UUID): remove the matching product if present.
    }
}
