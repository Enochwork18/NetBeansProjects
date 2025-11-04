/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package product;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

/**
 *
 * @author Bismark Enoch
 */
class Product {

    int id;
    String name;
    Float price;

    public Product(int id, String n, Float p) {
        this.id = id;
        this.name = n;
        this.price = p;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic heret
        List<Product> ProductList = new ArrayList<Product>();
        ProductList.add(new Product(1, "Hp Laptop", 20000f));
        ProductList.add(new Product(2, "Dell laptop", 30000f));
        ProductList.add(new Product(3, "Acer Laptop", 40000f));
        ProductList.add(new Product(4, "Samsong Laptop", 50000f));

        ProductList.forEach(P -> System.out.println(P.id + " " + P.name + " " + P.price));

        ProductList.stream().filter(P -> P.price > 30000f).forEach(P -> {
            System.out.println(P.name + " " + P.price);
        });

        List<Float> pr = ProductList.stream()
                .filter(P -> P.price > 30000f)
                .map(P -> P.price)
                .collect(Collectors.toList());

        System.out.println(pr);

        float tp = ProductList.stream()
                .map(P -> P.price)
                .reduce(0.0f, (sum, price)
                        -> sum + price);

        System.out.println(tp);

        float tp1 = ProductList.stream()
                .map(P -> P.price)
                .reduce(0.0f, (sum, Float)
                        -> sum + Float);

        System.out.println(tp1);

        double tp2 = ProductList.stream()
                .collect(Collectors.summingDouble(P -> P.price));

        System.out.println(tp2);

        Random sampleRand = new Random();
        sampleRand.ints().limit(5)
                .forEach(System.out::println);

        sampleRand.ints().limit(5).sorted()
                .forEach(System.out::println);

        String names = ProductList.stream()
                .map(P -> P.name)
                .collect(Collectors.joining(","));

        System.out.println(names);

    }

}
