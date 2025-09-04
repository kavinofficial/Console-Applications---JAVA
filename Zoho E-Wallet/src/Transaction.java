import java.util.Date;

public class Transaction {
    Date date;
    double amount;
    String category;
    String paymentType;
    boolean paymentDone;
    public Transaction(Date date, double amount, String category, String paymentType , boolean paymentDone) {
        this.date = date;
        this.amount = amount;
        this.category = category;
        this.paymentType = paymentType;
        this.paymentDone = paymentDone;
    }

    @Override
    public String toString()
    {
        return String.format("%-10s %-10f %-10s %-10s %-10s\n",date.getDate()+"/"+(date.getMonth()+1)+"/"+(1900 + date.getYear()),amount,category,paymentType,paymentDone?"Completed": "Failed");
    }
}
