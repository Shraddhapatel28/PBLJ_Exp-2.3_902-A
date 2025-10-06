package Experiment;

// PartC_StreamProductAnalysis.java
import java.util.*;
import java.util.stream.*;

class Product {
    String name;
    double price;
    String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return String.format("%s (%.2f, %s)", name, price, category);
    }
}

public class PartC {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Laptop", 75000, "Electronics"),
                new Product("Phone", 50000, "Electronics"),
                new Product("Refrigerator", 35000, "Home Appliances"),
                new Product("Washing Machine", 40000, "Home Appliances"),
                new Product("Mixer", 7000, "Home Appliances"),
                new Product("Shoes", 3000, "Fashion"),
                new Product("Jacket", 2500, "Fashion")
        );

        System.out.println("All Products:");
        products.forEach(System.out::println);

        // 1️⃣ Group by category
        System.out.println("\nGrouped by Category:");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((cat, list) -> {
            System.out.println(cat + ": " + list);
        });

        // 2️⃣ Most expensive product in each category
        System.out.println("\nMost Expensive Product in Each Category:");
        Map<String, Optional<Product>> maxPriceByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));
        maxPriceByCategory.forEach((cat, prod) ->
                prod.ifPresent(p -> System.out.println(cat + " → " + p)));

        // 3️⃣ Average price of all products
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));
        System.out.printf("%nAverage Price of All Products: %.2f%n", avgPrice);
    }
}

