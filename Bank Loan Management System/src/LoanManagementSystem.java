import java.util.*;

public class LoanManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Customer customer = null;
        Officer officer = null;
        LoanApplication  application = null;
        List<Loan> customerLoans = new ArrayList<>();

        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Loan Management System Menu ---");
            System.out.println("1. Register Customer");
            System.out.println("2. Register Loan Officer");
            System.out.println("3. Apply for Loan");
            System.out.println("4. Check the loan and approve/disapprove");
            System.out.println("5. Make Payment");
            System.out.println("6. View Loan Details");
            System.out.println("7. View Payment History");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    // Register Customer
                    System.out.println("\n--- Register Customer ---");
                    System.out.print("Enter Customer ID: ");
                    String customerId = scanner.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String customerName = scanner.nextLine();
                    System.out.print("Enter Branch Name: ");
                    String branchName = scanner.nextLine();
                    System.out.print("Enter IFSC Code: ");
                    String ifscCode = scanner.nextLine();
                    System.out.print("Enter Aadhar Number: ");
                    String aadharNo = scanner.nextLine();
                    System.out.print("Enter PAN Number: ");
                    String panNo = scanner.nextLine();
                    System.out.print("Enter Account Number: ");
                    String accNo = scanner.nextLine();
                    System.out.print("Enter Yearly Income: ");
                    double incomeAmount = scanner.nextDouble();
                    System.out.print("Enter Credit Score: ");
                    int creditScore = scanner.nextInt();
                    scanner.nextLine();

                    Income customerIncome = new Income("INC" + customerId, incomeAmount);
                    Credit customerCredit = new Credit("CR" + customerId, creditScore);
                    customer = new Customer(customerId, customerName, branchName, ifscCode, aadharNo, panNo, accNo, customerIncome, customerCredit);
                    System.out.println("Customer Registered Successfully!");
                    break;

                case 2:
                    // Register Loan Officer
                    System.out.println("\n--- Register Loan Officer ---");
                    System.out.print("Enter Officer ID: ");
                    String officerId = scanner.nextLine();
                    System.out.print("Enter Officer Name: ");
                    String officerName = scanner.nextLine();
                    System.out.print("Enter Branch Name: ");
                    String officerBranch = scanner.nextLine();
                    System.out.print("Enter IFSC Code: ");
                    String officerIfsc = scanner.nextLine();
                    System.out.print("Enter Position (e.g., Manager): ");
                    String officerPosition = scanner.nextLine();

                    officer = new Officer(officerId, officerName, officerBranch, officerIfsc, officerPosition);
                    System.out.println("Loan Officer Registered Successfully!");
                    break;

                case 3:
                    // Apply for a Loan
                    if (customer == null || officer == null) {
                        System.out.println("Please register a Customer and a Loan Officer first!");
                        break;
                    }
                    System.out.println("\n--- Apply for Loan ---");
                    System.out.print("Enter Loan ID: ");
                    String loanID = scanner.nextLine();
                    System.out.print("Enter Loan Type: ");
                    String loanType = scanner.nextLine();
                    System.out.print("Enter Loan Scheme: ");
                    String loanScheme = scanner.nextLine();
                    System.out.print("Enter Loan Amount: ");
                    double loanAmount = scanner.nextDouble();
                    System.out.print("Enter Interest Rate: ");
                    double interestRate = scanner.nextDouble();
                    scanner.nextLine();

                    Loan loan = new Loan(loanID + (customerLoans.size() + 1), loanType, loanScheme, loanAmount, 2 , 0, interestRate);
                    customerLoans.add(loan);
                    application = customer.applyForLoan(loan);

                    System.out.println("\nLoan Application Submitted: " + application);
                    officer.receiveLoanApplication(application);
                    break;
                case 4:
                    officer.verifyLoanApplication(application.getApplicationId());
                    break;
                case 5:
                    // Make a Payment
                    if (customerLoans.isEmpty()) {
                        System.out.println("No loans available! Apply for a loan first.");
                        break;
                    }
                    System.out.println("\n--- Make a Payment ---");
                    System.out.print("Enter Loan ID for Payment: ");
                    String loanId = scanner.nextLine();
                    Loan selectedLoan = null;
                    for (Loan l : customerLoans) {
                        if (l.getLoanId().equals(loanId)) {
                            selectedLoan = l;
                            break;
                        }
                    }

                    if (selectedLoan == null) {
                        System.out.println("Invalid Loan ID!");
                        break;
                    }

                    System.out.print("Enter Payment Amount: ");
                    double paymentAmount = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter Payment Method (UPI/NetBanking): ");
                    String paymentMethod = scanner.nextLine();
                    System.out.print("Enter Payment Details (e.g., UPI ID or Bank Details): ");
                    String paymentDetails = scanner.nextLine();

                    // Reduce Loan Principal Amount
                    double newPrincipal = selectedLoan.getAmountToBepaid() - paymentAmount;
                    selectedLoan.setAmountToBepaid(newPrincipal);

                    customer.addPayment(selectedLoan.getLoanId(), paymentAmount, paymentMethod, paymentDetails);
                    System.out.println("Payment Successful! Remaining Loan Balance: " + newPrincipal);
                    break;

                case 6:
                    // View Loan Details
                    if (customer == null) {
                        System.out.println("No customer registered yet!");
                        break;
                    }
                    customer.loanDetails();
                    break;

                case 7:
                    // View Payment History
                    if (customer == null) {
                        System.out.println("No customer registered yet!");
                        break;
                    }
                    customer.getFullPaymentHistory();
                    break;

                case 8:
                    // Exit System
                    exit = true;
                    System.out.println("Exiting Loan Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        scanner.close();
    }
}
