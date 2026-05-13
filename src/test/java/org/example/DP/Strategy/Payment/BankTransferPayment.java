package org.example.DP.Strategy.Payment;

public class BankTransferPayment implements PaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Payment via Bank Transfer "+amount);
    }
}
