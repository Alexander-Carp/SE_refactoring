package Payment;

import Core.Order;

public class OfflinePayment extends Payment {

    public OfflinePayment(double amount, Order order) {
        super(amount, order, "OFFLINE");
    }

    @Override
    public boolean pay(PaymentProcessor paymentProcessor) {
        boolean success = true;
        m_state = PaymentState.OPEN;
        return success;
    }
}
