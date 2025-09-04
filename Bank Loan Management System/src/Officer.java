import java.util.ArrayList;
import java.util.List;

public class Officer extends User{
    private String position;
    private List<LoanApplication> applications;
    private List<LoanApplication> loansApproved;

    public Officer(String userId , String userName , String branch , String ifsc , String position)
    {
        super(userId , userName,branch,ifsc);
        this.position = position;
        this.applications = new ArrayList<>();
        this.loansApproved = new ArrayList<>();
    }

    @Override
    public void getDetails() {
        System.out.println("Officer ID : "+super.getUserId());
        System.out.println("Officer Name : "+super.getUserName());
        System.out.println("Officer branch : "+super.getUserBranch());
        System.out.println("Officer IFSC Code : "+super.getUserBranchIFSCCode());
        System.out.println("Officer position : "+position);
        System.out.println("Waiting for Officer's approval : "+applications);
        System.out.println("Officer approved Applications : "+loansApproved);
    }

    public void receiveLoanApplication(LoanApplication application) {
        applications.add(application);
        System.out.println("Loan application received from " + application.getCustomer().getUserName());
    }

    public void verifyLoanApplication(String applicationId) {
        for (LoanApplication application : applications) {
            if (application.getApplicationId().equals(applicationId)) {
                Loan loan = application.getLoan();
                Customer customer = application.getCustomer();

                System.out.println("Verifying Loan Application for: " + customer.getUserName());

                if (customer.getCredit().getCreditScore() > 700 && customer.getIncome().getIncomeAmt() > loan.getLoanAmt() / 4) {
                    loan.setLoanSanctioned(true);
                    loansApproved.add(application);
                    customer.getLoans().add(loan);
                    System.out.println("Loan Approved!");
                } else {
                    System.out.println("Loan Rejected: Low Credit Score or Insufficient Income.");
                }
                applications.remove(application);
                return;
            }
        }
        System.out.println("Loan Application Not Found.");
    }
}
