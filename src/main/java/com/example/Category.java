package com.example;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public final class Category {
//Use a private constructor and a public static factory Category.of(String name).
    private final String name; //immutable, defienierar objektet. samma för alla produkter med samma category

    private static final Map<String, Category> cache =new ConcurrentHashMap<>(); //lagra de skapade kategorierna(resultat)

    private Category(String name) {
        this.name=name; //alla produkter har olika id men delar samma category

    }

    public String getName() {
        return this.name;
    }



    private static String normalizeName(String rawName){
        if (rawName==null || rawName.isBlank()){
            return null;
        }
        String trimmed=rawName.trim();
        if(trimmed.isEmpty()){
            return null;
        }

        return trimmed.substring(0,1).toUpperCase() +
                trimmed.substring(1).toLowerCase();


    }

    public static Category of (String rawName){
        if (rawName==null){
            throw new IllegalArgumentException("Category name can't be null");
        }
        //normalisera namn
        String normalizedName=normalizeName(rawName);

        if(normalizedName==null){
            throw new IllegalArgumentException("Category name can't be blank");
        }

        return cache.computeIfAbsent(normalizedName, Category::new);


    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Category category)) return false;
        return Objects.equals(name, category.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return "Category{" +
                "name='" + name + '\'' +
                '}';
    }
}
