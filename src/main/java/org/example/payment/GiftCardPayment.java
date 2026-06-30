package org.example.payment;

import org.example.model.PaymentResult;

public class GiftCardPayment extends PaymentMethod{
    private final String code;
    private double balance;

    public GiftCardPayment(String code, double balance) {
        // TODO: contructor

        super("Gift Card");
        this.code = code;
        this.balance = balance;
    }

    @Override
    public PaymentResult processPayment(double amount){
        // TODO: check if balance is enough

        if (code == null || code.isBlank()){
            return new PaymentResult(false, "Gift card code is required.");
        }

        if (balance< amount){
            return new PaymentResult(false, "Insufficient gift card balance.");
        }

        balance = balance - amount;
        return new PaymentResult(true, "Paid " + amount + " using gift card");
    }
}
