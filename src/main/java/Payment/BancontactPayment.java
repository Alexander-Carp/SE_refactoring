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
        m_state = PaymentState.OPEN;
        m_amount += COST;
        if (paymentProcessor.m_externalPayments.bancontactPayment(this)) {
            m_state = PaymentState.SUCCEED;
        } else {
            m_state = PaymentState.FAILED;
        }
        return success;
    }
}
