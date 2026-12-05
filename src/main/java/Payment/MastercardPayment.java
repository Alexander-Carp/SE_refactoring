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
        m_state = PaymentState.OPEN;
        m_amount += COST;
        if (paymentProcessor.m_externalPayments.mastercardPayment(this)) {
            m_state = PaymentState.SUCCEED;
        } else {
            m_state = PaymentState.FAILED;
        }
        return success;
    }
}
