package org.example.DP.Decorator.Coffee;

public class NormalCoffee implements Coffee{
    @Override
    public String getDescription() {
        return "Simple Coffee";
    }

    @Override
    public Double getCost() {
        return 5.0;
    }
}
