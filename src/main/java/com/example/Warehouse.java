package com.example;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class Warehouse {
    //lagra produkterna
    private final Map<UUID,Product> products;
    //spåra ändrade produkter
    private final Set<Product>changedProducts;
    //lagra singletoninstanser per namn:
    private static final Map<String, Warehouse> instances =new ConcurrentHashMap<>();

    //privat konstruktor för att hindra direkt instansiering
    private Warehouse(){ // endast getInstance kan skapa instanser
        this.products=new HashMap<>();
        this.changedProducts=new HashSet<>();

    }
    public static Warehouse getInstance(String name){
        //getInstance(String name) returns the same instance per unique name.
        // Singleton-säkerställer att en klass endast har en enda instans som ger en åtkomstpunkt för den åt alla
        //Hämta en befintlig eller skapa en ny om den inte finns
        return instances.computeIfAbsent(name, k->new Warehouse());
    }

    public void addProduct(Product product){
        if (product==null) { //förhindrar NullPOinterException
            throw new IllegalArgumentException("Product cannot be null.");
        }
        if(this.products.containsKey(product.uuid())){
            throw new IllegalArgumentException("Product with that id already exists, use updateProduct for updates.");
        }
        this.products.put(product.uuid(), product);

    }

    public List<Product> getProducts(){
        return Collections.unmodifiableList((new ArrayList<>(this.products.values())));
        //getProducts(): return an unmodifiable copy. //vi exponerar inte det interna innehållet
    }

    public Optional<Product> getProductById(UUID id){
        return Optional.ofNullable(this.products.get(id));

        //getProductById(UUID): return Optional.
    }

    public void updateProductPrice(UUID id, BigDecimal price){
//updateProductPrice(UUID, BigDecimal): when not found, throw
// NoSuchElementException("Product not found with id: ").
// Also track changed products in getChangedProducts().
        Product product=this.getProductById((id))
                .orElseThrow(()->new NoSuchElementException("Product not found with id: " + id));

        product.price(price); // Använder getter-namn som setter, som kravspecen antyder: price(BigDecimal)

        //changedProduct:
        this.changedProducts.add(product);

    }

    public List<Product>getChangedProducts(){
        return Collections.unmodifiableList(new ArrayList<>(this.changedProducts));
    }



    public List<Perishable> expiredProducts(){
        //expiredProducts(): return List that are expired.
        return this.products.values().stream()
                //ta bort allt som inte är perishable
                .filter(product -> product instanceof Perishable)
                //typecast till perishables
                .map(product -> (Perishable)product)
                //vi vill bara se de utgångna (isExpired)
                .filter(Perishable::isExpired)
                //kvar:
                .collect(Collectors.toList());


    }

    public List<Shippable> shippableProducts(){
        //shippableProducts(): return List from stored products.
        return this.products.values().stream()
                .filter(product->product instanceof Shippable)
                .map(product->(Shippable)product)
                .collect(Collectors.toList());
    }

    public void remove(UUID id){

        //remove(UUID): remove the matching product if present.

        Product removedProduct=this.products.remove(id);
        // Om produkten fanns och var en ändrad produkt, ta bort den från spårnings-setet också.
        if(removedProduct!=null){
            this.changedProducts.remove(removedProduct);
        }


    }

    public static void clearProducts(){ //så att testerna går igenom med rensning-vi har en statisk map
        instances.clear();
    }

    public Map<Category, List<Product>> getProductsGroupedByCategories() {
        return this.products.values().stream()
                .collect(Collectors.groupingBy(Product::category));
    }

    public boolean isEmpty() {
        //vi behöver kolla om lagret är tomt(true) annars false
        //är produktmappen tom:
        return this.products.isEmpty();
    }
}
