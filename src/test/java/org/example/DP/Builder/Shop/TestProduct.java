package org.example.DP.Builder.Shop;

public class TestProduct {
    public static void main(String[] args) {
        //Use Case 1
        Product prod1 = new Product.ProductBuilder("Apple MacBook Pro", 1000).build();
        System.out.println(prod1);

        Product prod2 = new Product.ProductBuilder("Iphone", 500).setCategory("Electric").setDiscount(5).build();
        System.out.println(prod2);
    }
}
