public class LoanApplication {
    private String applicationId;
    private Customer customer;
    private Loan loan;

    public LoanApplication(String applicationId, Customer customer, Loan loan) {
        this.applicationId = applicationId;
        this.customer = customer;
        this.loan = loan;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Loan getLoan() {
        return loan;
    }

    public void setLoan(Loan loan) {
        this.loan = loan;
    }
}
