package org.example.DP.Strategy.Payment;

public class CreditCardPayment implements PaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Payment via Credit Card "+amount);
    }
}
