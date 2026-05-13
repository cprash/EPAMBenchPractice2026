package org.example.DP.Decorator.Coffee;

public class SugarDecorator extends CoffeeDecorator{

    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " Sugar";
    }

    @Override
    public Double getCost() {
        return coffee.getCost()+0.5;
    }
}
