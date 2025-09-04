public class NetBankingPayment extends Payment{
    private String netbankingId;

    public NetBankingPayment(String paymentId, double amountPaid) {
        super(paymentId, amountPaid);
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
