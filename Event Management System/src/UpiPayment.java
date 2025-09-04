public class UpiPayment implements Payment{
    private final String upiId;

    public UpiPayment(String upiId)
    {
        this.upiId = upiId;
    }
    @Override
    public void pay(double amount) {
        System.out.println("User payment successfull UPI ID "+upiId);
    }
}
