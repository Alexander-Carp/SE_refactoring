package Payment;

import Core.Order;

public class Payment {

	private static double m_cost_visa = 0.25;
	private static double m_cost_mastercard = 0.2;
	private static double m_cost_bancontact = 0.1;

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

	public boolean pay(PaymentProcessor paymentProcessor) {
		boolean success = true;
		m_state = PaymentState.OPEN;
		if (m_type == "VISA") {
			m_amount += m_cost_visa;
			if (paymentProcessor.m_externalPayments.visaPayment(this)) {
				m_state = PaymentState.SUCCEED;
			} else {
				m_state = PaymentState.FAILED;
			}
		} else if (m_type == "MASTERCARD") {
			m_amount += m_cost_mastercard;
			if (paymentProcessor.m_externalPayments.mastercardPayment(this)) {
				m_state = PaymentState.SUCCEED;
			} else {
				m_state = PaymentState.FAILED;
			}
		} else if (m_type == "BANCONTACT") {
			m_amount += m_cost_bancontact;
			if (paymentProcessor.m_externalPayments.bancontactPayment(this)) {
				m_state = PaymentState.SUCCEED;
			} else {
				m_state = PaymentState.FAILED;
			}
		} else if (m_type == "OFFLINE") {

		}

		return success;
	}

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
