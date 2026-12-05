package Payment;

import Core.Order;

public class BancontactPayment extends Payment {
    private static final double COST = 0.1;

    public BancontactPayment(double amount, Order order) {
        super(amount, order, "BANCONTACT");
    }

    @Override
    public boolean pay(PaymentProcessor paymentProcessor) {
        boolean success = true;
        setState(PaymentState.OPEN);
        setAmount(getAmount() + COST);
        if (paymentProcessor.getExternalPayments().bancontactPayment(this)) {
            setState(PaymentState.SUCCEED);
        } else {
            setState(PaymentState.FAILED);
        }
        return success;
    }
}
