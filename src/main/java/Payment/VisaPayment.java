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
        m_state = PaymentState.OPEN;
        m_amount += COST;
        if (paymentProcessor.m_externalPayments.visaPayment(this)) {
            m_state = PaymentState.SUCCEED;
        } else {
            m_state = PaymentState.FAILED;
        }
        return success;
    }
}
