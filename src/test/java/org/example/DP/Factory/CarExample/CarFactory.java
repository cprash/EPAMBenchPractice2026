package org.example.DP.Factory.CarExample;

public class CarFactory {

    public Car getCar(String car) {
        if (car.equalsIgnoreCase("SUV"))
            return new SUV();
        else if (car.equalsIgnoreCase("Sedan"))
            return new Sedan();
        else if (car.equalsIgnoreCase("Coupe"))
            return new Coupe();
         else return null;
    }
}
