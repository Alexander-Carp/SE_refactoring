package Payment;

public class PaymentProcessor {

    private ExternalPayments m_externalPayments;

	public PaymentProcessor(ExternalPayments externalPayment) {
		m_externalPayments = externalPayment;
	}

	public ExternalPayments getExternalPayments() {
		return m_externalPayments;
	}

	public void setExternalPayments(ExternalPayments m_externalPayments) {
		this.m_externalPayments = m_externalPayments;
	}
}
