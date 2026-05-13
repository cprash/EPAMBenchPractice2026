package org.example.DP.Strategy.Payment;

/*
* First create an Interface Strategy Interface/Aclass
* It should have one abstract method
* Next create all the concrete Strategy classes where each class implements Strategy.
* Next main point is Client classes will not directly interact with Strategies.
* There will be a Context class which will have reference of Strategy Interface and
* constructor/setter and another method that will call the corresponding payment abstract method .
* These follow SRP priniciple
* */
public interface PaymentStrategy {
    void pay(double amount);
}
