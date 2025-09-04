import java.util.*;

abstract class Payment {
    private String paymentId;
    private double amountPaid;
    private Date paymentDate;

    public Payment(String paymentId, double amountPaid) {
        this.paymentId = paymentId;
        this.amountPaid = amountPaid;
        this.paymentDate = new Date();
    }

    public String getPaymentId() { return paymentId; }
    public double getAmountPaid() { return amountPaid; }
    public Date getPaymentDate() { return paymentDate; }

    public abstract void processPayment(Loan loan);
}
