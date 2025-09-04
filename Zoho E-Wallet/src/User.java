import java.util.ArrayList;
import java.util.List;

public class User {
    String userId;
    String userName;
    String password;
    String phoneNumber;
    String email;
    Bank bank;
    List<Transaction> history;
    List<Transaction> walletHistory;
    Bill unpaid;
    double eWallet;

    public User(String userId, String userName, String password, String phoneNumber, String email) {
        this.userId = userId;
        this.userName = userName;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.history = new ArrayList<>();
        this.walletHistory = new ArrayList<>();
        this.eWallet = 5000;
    }
    public void addBank(Bank bank)
    {
        this.bank = bank;
    }
}
