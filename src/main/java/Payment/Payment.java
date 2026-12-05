package Payment;

import Core.Order;

public abstract class Payment {

    private PaymentState m_state;
	private double m_amount;
	private Order m_order;
	private String m_type;
	
	public Payment(double amount, Order order, String type) {
		m_amount = amount;
		m_order = order;
		m_type = type;
		m_state = PaymentState.STARTED;
	}

	public PaymentState getState() {
		return m_state;
	}

	public void setState(PaymentState m_state) {
		this.m_state = m_state;
	}

	public double getAmount() {
		return m_amount;
	}

	public void setAmount(double m_amount) {
		this.m_amount = m_amount;
	}

	public Order getOrder() {
		return m_order;
	}

	public void setOrder(Order m_order) {
		this.m_order = m_order;
	}

	public String getType() {
		return m_type;
	}

	public void setType(String m_type) {
		this.m_type = m_type;
	}

	public abstract boolean pay(PaymentProcessor paymentProcessor);

	protected boolean initiatePayment(double COST) {
		boolean success = true;
		setState(PaymentState.OPEN);
		setAmount(getAmount() + COST);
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
