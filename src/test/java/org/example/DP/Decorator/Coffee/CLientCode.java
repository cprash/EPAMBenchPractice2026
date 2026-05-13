package org.example.DP.Decorator.Coffee;

public class CLientCode {

    public static void main(String[] args) {
        Coffee coffee = new CreamDecorator(new MilkDecorator(new CoffeeDecorator(new NormalCoffee())));

        System.out.println(coffee.getDescription());
        System.out.println(coffee.getCost());
    }
}
