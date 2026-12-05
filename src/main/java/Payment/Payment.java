package Payment;

import Core.Order;

public abstract class Payment {

	public PaymentState m_state;
	public double m_amount;
	public Order m_order;
	public String m_type;
	
	public Payment(double amount, Order order, String type) {
		m_amount = amount;
		m_order = order;
		m_type = type;
		m_state = PaymentState.STARTED;
	}

	public abstract boolean pay(PaymentProcessor paymentProcessor);

	public void setOfflinePayed() {
		if (m_type == "OFFLINE") {
			m_state = PaymentState.SUCCEED;
		}
	}

	public void cancelPayment() {
		m_state = PaymentState.ABORTED;
	}

	public PaymentState getPaymentState() {
		return m_state;
	}
}
