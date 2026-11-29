package shop.testdouble;

import shop.exception.PaymentFailedException;
import shop.payment.PaymentMethod;

public class FakePaymentMethod implements PaymentMethod {
    private long lastAmount;
    private int callCount;

    public FakePaymentMethod() {
    }

    @Override
    public String name() {
        return "Fake";
    }

    @Override
    public void pay(long amount) throws PaymentFailedException {
        this.lastAmount = amount;
        this.callCount++;
    }

    public long getLastAmount() {
        return lastAmount;
    }

    public int getCallCount() {
        return callCount;
    }
}