package Payment;

import Core.Order;

public class OfflinePayment extends Payment {
    private static final double COST = 0;

    public OfflinePayment(double amount, Order order) {
        super(amount, order, "OFFLINE");
    }

    @Override
    public boolean pay(PaymentProcessor paymentProcessor) {
        boolean success = initiatePayment(COST);
        return success;
    }
}
