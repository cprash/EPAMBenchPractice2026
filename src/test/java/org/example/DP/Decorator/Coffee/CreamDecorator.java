package org.example.DP.Decorator.Coffee;

public class CreamDecorator extends CoffeeDecorator{

    public CreamDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " Cream";
    }

    @Override
    public Double getCost() {
        return coffee.getCost()+ 2.0;
    }
}
