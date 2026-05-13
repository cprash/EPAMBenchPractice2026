package org.example.DP.Strategy.Payment;

public class PaymentContext {
    private PaymentStrategy paymentStrategy;

    public PaymentContext(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void makePayment(Double amount){
        paymentStrategy.pay(amount);
    }
}
