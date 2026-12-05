package Payment;

import Core.Order;

public class VisaPayment extends Payment {
    private static final double COST = 0.25;

    public VisaPayment(double amount, Order order) {
        super(amount, order, "VISA");
    }

    @Override
    public boolean pay(PaymentProcessor paymentProcessor) {
        boolean success = true;
        setState(PaymentState.OPEN);
        setAmount(getAmount() + COST);
        if (paymentProcessor.getExternalPayments().visaPayment(this)) {
            setState(PaymentState.SUCCEED);
        } else {
            setState(PaymentState.FAILED);
        }
        return success;
    }
}
