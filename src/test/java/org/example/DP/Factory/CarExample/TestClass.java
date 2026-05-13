package org.example.DP.Factory.CarExample;

public class TestClass {
    public static void main(String[] args) {
        CarFactory carFactory = new CarFactory();
        Car car = carFactory.getCar("SUV");
        car.assemble();
    }
}
