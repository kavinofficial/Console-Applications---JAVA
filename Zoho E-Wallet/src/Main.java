import java.security.SecureRandom;
import java.time.LocalDate;
import java.util.*;

public class Main {
    public static int zohoWalletId = 1;
    public static int billCnt = 1;
    public static int eWalletCnt = 0;
    public static Scanner s = new Scanner(System.in);
    public static HashMap<String , User> users = new HashMap<>();
    public static String[] paymentModes = new String[]{"Bank" , "E-Wallet"};
    public static List<String> categories = new ArrayList<>(Arrays.asList("dining","books","travel","subscription","entertainment"));

    public static String generateOTP()
    {
        Random random = new Random();
        String OTP = "";
        for(int i=0 ; i<4 ; i++)
        {
            OTP+=(random.nextInt(0,9));
        }
        return OTP;
    }
    public static boolean signUp(String username , String mobile , String email , String password)
    {
        if(users.containsKey(username))
            return false;
        User newUser = new User("W"+(zohoWalletId++) , username , password , mobile , email);
        users.put(username , newUser);
        return true;
    }
    public static boolean signIn(String username , String password)
    {
        if(!users.containsKey(username))
            return false;
        return users.get(username).userName.equals(username) && users.get(username).password.equals(password);
    }
    public static void addbank(String username)
    {
        User user = users.get(username);
        System.out.println("Add Bank Account :");
        System.out.println("Enter Account number :");
        String accNo = s.nextLine();
        System.out.println("Enter bank name :");
        String bankName = s.nextLine();
        System.out.println("Enter balance amount :");
        double balance = s.nextDouble();
        user.addBank(new Bank(accNo , bankName , balance));
        System.out.println("Account number : "+accNo+" of bank : "+bankName+" is linked with E-Wallet");
    }
    public static void updateBank(String username)
    {
        Bank bank = users.get(username).bank;
        System.out.println("Account number : "+bank.accountNumber+" of bank : "+bank.bankName+" already exists!");
        System.out.println("Update bank account :");
        System.out.println("Enter new Account number : ");
        String accNo = s.nextLine();
        System.out.println("Enter new bank name : ");
        String bankName = s.nextLine();
        System.out.println("Enter new balance amount :");
        double balance = s.nextDouble();
        bank.accountNumber = accNo;
        bank.bankName = bankName;
        bank.balanceAmount = balance;
        System.out.println("Bank details are updated successfully!!");
    }
    public static void payUnsettled(String username)
    {
        User user = users.get(username);
        Bill bill = user.unpaid;
        if(bill.amount > user.bank.balanceAmount)
        {
            System.out.println("InSufficient bank balance !!");
            return;
        }
        user.bank.balanceAmount-= bill.amount;
        System.out.println("Unpaid amount settled from bank");
        eWalletCnt = 0;
        user.eWallet = 5000;
        System.out.println("E-Wallet restored to 5000");
        user.unpaid = null;
    }
    public static void pay(String username , Date date , double price , int selection , int paymentMode)
    {
        User user = users.get(username);
        Transaction transaction = new Transaction(date,price, categories.get(selection-1), paymentModes[paymentMode-1],false);
        if(paymentMode == 1)
        {
            if(user.bank.balanceAmount < price)
            {
                System.out.println("Not enough money in account to proceed transaction");
                user.history.add(transaction);
                return;
            }
            String OTP = generateOTP();
            System.out.println("OTP : "+OTP);
            System.out.println("Enter the OTP to begin transaction :");
            String otp = s.nextLine();
            if(!OTP.equals(otp))
            {
                System.out.println("OTP is invalid , transaction failed");
                user.history.add(transaction);
                return;
            }
            user.bank.balanceAmount-=price;
            transaction.paymentDone = true;
            user.history.add(transaction);
            System.out.println("Transaction completed !");
            return;
        }
        if(eWalletCnt == 5)
        {
            System.out.println("Pay the unpaid amount to use this !!");
            payUnsettled(username);
            return;
        }
        if(user.eWallet < price)
        {
            System.out.println("Not enough money in E-Wallet to proceed transaction");
            user.history.add(transaction);
            return;
        }
        String OTP = generateOTP();
        System.out.println("OTP : "+OTP);
        System.out.println("Enter the OTP to begin transaction :");
        String otp = s.nextLine();
        if(!OTP.equals(otp))
        {
            System.out.println("OTP is invalid , transaction failed");
            user.history.add(transaction);
            return;
        }
        user.eWallet-=price;
        transaction.paymentDone = true;
        eWalletCnt++;
        user.history.add(transaction);
        user.walletHistory.add(transaction);
        System.out.println("Transaction completed !");
        if(eWalletCnt == 5)
        {
            System.out.println("Pay the unSettled amount !!!");
            double amount= 0;
            List<Transaction> bills = user.walletHistory.stream().filter(transaction1 -> transaction1.paymentDone).toList();
            for(Transaction transaction1 : bills)
            {
                amount+=transaction1.amount;
            }
            user.unpaid = new Bill("B"+(billCnt++) , bills , amount);
            payUnsettled(username);
        }
    }
    public static void dailyReport(String username)
    {
        System.out.println("Enter today's date :");
        String today = s.nextLine();
        Date todayDate = new Date(today);
        List<Transaction> filtered = users.get(username).history.stream().filter(transaction -> transaction.date.equals(todayDate)).toList();
        double totalAmount = 0;
        System.out.println("Daily Report :");
        System.out.printf("%-10s %-10s %-10s %-10s %-10s\n","Date","Amount","Category","Payment Type","Transaction status");
        for(Transaction transaction : filtered)
        {
            System.out.println(transaction);
            totalAmount+=transaction.amount;
        }
        System.out.println("Total amount : "+totalAmount);
    }
//    public static void weeklyReport(String username)
//    {
//        System.out.println("Enter today's date :");
//        String today = s.nextLine();
//        LocalDate endDate;
//        endDate = LocalDate.parse(today);
//        LocalDate startDate = endDate.minusDays(6);
//        List<Transaction> filtered = users.get(username).history.stream().filter(transaction -> transaction.date.after(startDate) || transaction.date.before(endDate)).toList();
//        double totalAmount = 0;
//        System.out.println("Weekly Report :");
//        System.out.printf("%-10s %-10s %-10s %-10s %-10s\n","Date","Amount","Category","Payment Type","Transaction status");
//        for(Transaction transaction : filtered)
//        {
//            System.out.println(transaction);
//            totalAmount+=transaction.amount;
//        }
//        System.out.println("Total amount : "+totalAmount);
//    }
    public static void showHistory(String username)
    {
        User user = users.get(username);
        System.out.println("Total Transactions : "+user.history.size());
        System.out.println("E-Wallet balance : "+user.eWallet);
        System.out.println("Bank balance : "+user.bank.balanceAmount);

        System.out.println("Choose filter options [1.All / 2.Date / 3.Category] :");
        int filter = s.nextInt();
        if(filter!=1 && filter!=2 && filter!=3)
        {
            System.out.println("Illegal filter option !");
            return;
        }
        List<Transaction> filtered = new ArrayList<>();
        if(filter == 1)
        {
            filtered = user.history;
        }
        else if(filter == 2)
        {
            s.nextLine();
            System.out.println("Enter from date :");
            String from = s.nextLine();
            System.out.println("Enter to date :");
            String to = s.nextLine();
            Date fromDate = new Date(from);
            Date toDate = new Date(to);
            filtered = user.history.stream().filter(transaction -> (transaction.date.equals(fromDate) || transaction.date.equals(toDate) || (transaction.date.after(fromDate) && transaction.date.before(toDate))) && transaction.paymentDone).toList();
        }
        else if(filter == 3)
        {
            s.nextLine();
            String category = s.nextLine();
            filtered = user.history.stream().filter(transaction -> transaction.category.equals(category) && transaction.paymentDone).toList();
        }
        if(filtered.isEmpty())
        {
            System.out.println("No transactions processed");
            return;
        }
        double totalAmount = 0;
        System.out.printf("%-10s %-10s %-10s %-10s %-10s\n","Date","Amount","Category","Payment Type","Transaction status");
        for(Transaction transaction : filtered)
        {
            System.out.println(transaction);
            totalAmount+=transaction.amount;
        }
        System.out.println("Total amount : "+totalAmount);
        dailyReport(username);
    }
    public static void userMenu(String username)
    {
        s.nextLine();
        String choice1 = (users.get(username).bank == null)?"Add":"Update";
        while (true)
        {
            System.out.println("1. "+choice1+" bank details");
            System.out.println("2. pay and purchase");
            System.out.println("3. Transaction history and filters");
            System.out.println("4. Bill generation and settlement");
            System.out.println("5. Rewards and redeem");
            System.out.println("6. Penalties and late payments");
            System.out.println("7. Freeze accounts");
            System.out.println("8. Logout");

            int choice = s.nextInt();
            s.nextLine();
            switch (choice)
            {
                case 1:
                    if(choice1.equalsIgnoreCase("add"))
                    {
                        addbank(username);
                        choice1 = "Update";
                    }
                    else
                        updateBank(username);
                    break;
                case 2:
                    System.out.println("Enter the date [MM/DD/YY]:");
                    String strDate = s.nextLine();
                    Date date = new Date(strDate);
                    System.out.println("Enter the amount :");
                    double price = s.nextDouble();
                    System.out.println("Select the category: ");
                    System.out.println("1. dining");
                    System.out.println("2. books");
                    System.out.println("3. travel");
                    System.out.println("4. subscription");
                    System.out.println("5. entertainment");
                    int selection = s.nextInt();
                    if(selection <=0 || selection > categories.size())
                    {
                        System.out.println("Illegal category selected");
                        s.nextLine();
                        break;
                    }
                    System.out.println("Choose payment type : [1. Bank account / 2. Zoho wallet]");
                    int paymentMode = s.nextInt();
                    if(paymentMode!=1 && paymentMode!=2)
                    {
                        System.out.println("Illegal payment mode selected");
                        s.nextLine();
                        break;
                    }
                    s.nextLine();
                    pay(username , date , price , selection , paymentMode);
                    break;
                case 3:
                    showHistory(username);
                    break;
                case 8:
                    System.out.println("User with username : "+username+" is logged out");
                    return;
            }
        }
    }
    public static void main(String[] args) {
        while (true)
        {
            System.out.println("Zoho E-wallet :");
            System.out.println("1. Signup");
            System.out.println("2. Signin");

            int choice = s.nextInt();
            s.nextLine();
            switch (choice)
            {
                case 1:
                    System.out.println("Signup window :");
                    System.out.println("Enter fullName :");
                    String userName = s.nextLine();
                    System.out.println("Enter mobileNumber :");
                    String mobile = s.nextLine();
                    System.out.println("Enter emailId :");
                    String email = s.nextLine();
                    System.out.println("Set Password :");
                    String password = s.nextLine();
                    if(signUp(userName , mobile , email , password))
                    {
                        System.out.println("User signed with username : "+userName);
                        break;
                    }
                    else
                    {
                        System.out.println("User already exists !!");
                    }
                    break;
                case 2:
                    System.out.println("Signin Window :");
                    System.out.println("Enter userName :");
                    userName = s.nextLine();
                    System.out.println("Enter password");
                    password = s.nextLine();
                    if(signIn(userName , password))
                    {
                        System.out.println("User name : "+userName+" logged in");
                        userMenu(userName);
                    }
                    else
                    {
                        System.out.println("Username mismatches with your password!!");
                    }
                    break;
            }
        }
    }
}