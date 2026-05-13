package org.example.DP.Strategy.Payment;

public class StrategyRunner {
    public static void main(String[] args) {
        PaymentContext paymentContext = new PaymentContext(new CreditCardPayment());
        paymentContext.makePayment(22.2);
    }
}
