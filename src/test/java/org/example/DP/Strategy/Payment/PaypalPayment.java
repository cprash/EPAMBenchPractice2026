package org.example.DP.Strategy.Payment;

public class PaypalPayment implements PaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Payment via Paypal "+amount);
    }
}
