package Payment;

import Core.Order;

public class MastercardPayment extends Payment {
    private static final double COST = 0.2;

    public MastercardPayment(double amount, Order order) {
        super(amount, order, "MASTERCARD");
    }

    @Override
    public boolean pay(PaymentProcessor paymentProcessor) {
        boolean success = true;
        setState(PaymentState.OPEN);
        setAmount(getAmount() + COST);
        if (paymentProcessor.getExternalPayments().mastercardPayment(this)) {
            setState(PaymentState.SUCCEED);
        } else {
            setState(PaymentState.FAILED);
        }
        return success;
    }
}
