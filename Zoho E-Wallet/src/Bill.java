import java.util.List;

public class Bill {
    String billId;
    List<Transaction> unpaidTransactions;
    double amount = 0;

    public Bill(String billId, List<Transaction> unpaidTransactions , double amount) {
        this.billId = billId;
        this.amount = amount;
        this.unpaidTransactions = unpaidTransactions;
    }
}
