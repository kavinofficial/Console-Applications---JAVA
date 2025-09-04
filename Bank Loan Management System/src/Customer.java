import java.util.ArrayList;
import java.util.List;

public class Customer extends User {
    private String aadharNo;
    private String panNo;
    private String accNo;
    private Income income;
    private Credit credit;
    private List<Loan> loans;
    private List<Payment> paymentHistory;
    public Customer(String userId , String userName , String branch , String ifsc , String aadharNo , String panNo , String accNo , Income income , Credit credit)
    {
        super(userId , userName , branch , ifsc);
        this.aadharNo = aadharNo;
        this.panNo = panNo;
        this.accNo = accNo;
        this.income = income;
        this.credit = credit;
        this.loans = new ArrayList<>();
        this.paymentHistory = new ArrayList<>();
    }

    @Override
    public void getDetails() {
        System.out.println("Customer ID "+super.getUserId());
        System.out.println("Customer Name "+super.getUserName());
        System.out.println("Customer branch "+super.getUserBranch());
        System.out.println("Customer IFSC Code "+super.getUserBranchIFSCCode());
    }
    public void getFullPaymentHistory()
    {
        System.out.println("Payment History : ");
        for(Payment payment : paymentHistory)
        {
            System.out.println("Payment ID : "+payment.getPaymentId());
            System.out.println("Payment Date : "+payment.getPaymentDate());
            System.out.println("Amount paid  : "+payment.getAmountPaid());
        }
        System.out.println();
    }
    public void loanDetails()
    {
        System.out.println("Loan Details : ");
        for(Loan loan : loans)
        {
            System.out.println("Loan ID : "+loan.getLoanId());
            System.out.println("Loan Type : "+loan.getLoanType());
            System.out.println("Loan Amount : "+loan.getLoanAmt());
            System.out.println("Loan Interest : "+loan.getInterest());
            System.out.println("Loan amount paid till now : "+loan.getAmtPaid());
        }
    }

    public String getAadharNo() {
        return aadharNo;
    }

    public void setAadharNo(String aadharNo) {
        this.aadharNo = aadharNo;
    }

    public Credit getCredit() {
        return credit;
    }

    public void setCredit(Credit credit) {
        this.credit = credit;
    }

    public Income getIncome() {
        return income;
    }

    public void setIncome(Income income) {
        this.income = income;
    }

    public String getAccNo() {
        return accNo;
    }

    public void setAccNo(String accNo) {
        this.accNo = accNo;
    }

    public String getPanNo() {
        return panNo;
    }

    public void setPanNo(String panNo) {
        this.panNo = panNo;
    }
    public List<Loan> getLoans()
    {
        return loans;
    }
    public LoanApplication applyForLoan(Loan loan) {
        return new LoanApplication("L111", this, loan);
    }

    public void addPayment(String loanId, double amount, String paymentType, String details) {
        Loan selectedLoan = null;

        for (Loan loan : loans) {
            if (loan.getLoanId().equals(loanId)) {
                selectedLoan = loan;
                break;
            }
        }

        if (selectedLoan == null) {
            System.out.println("Loan ID not found for customer.");
            return;
        }

        Payment payment = null;
        String paymentId = "P" + (this.paymentHistory.size() + 1);

        if (paymentType.equalsIgnoreCase("UPI")) {
            payment = new UpiPayment(paymentId, amount, details);
        } else if (paymentType.equalsIgnoreCase("NetBanking")) {
                payment = new NetBankingPayment(paymentId, amount);
        } else {
            System.out.println("Invalid payment format");
            return;
        }
        payment.processPayment(selectedLoan);
        this.paymentHistory.add(payment);
    }
}
