public class UpiPayment extends Payment{
    private String upiId;

    public UpiPayment(String paymentId, double amountPaid, String upiId) {
        super(paymentId, amountPaid);
        this.upiId = upiId;
    }

    @Override
    public void processPayment(Loan loan) {
        if (loan.getLoanAmt() > 0) {
            loan.setAmtPaid(loan.getAmtPaid() + getAmountPaid());
            System.out.println("Payment Successful: ₹" + getAmountPaid());
            System.out.println("Remaining Loan Amount: ₹" + loan.getLoanAmt());
        } else {
            System.out.println("Loan already paid off!");
        }
    }
}
