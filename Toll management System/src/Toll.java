import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Toll {
    String tollId;
    double amountCollected;
    double cashToBePaid;
    HashMap<String , Vehicle> vehiclesPassed;

    public Toll(String tollId , double cashToBePaid) {
        this.tollId = tollId;
        this.cashToBePaid = cashToBePaid;
        this.vehiclesPassed = new HashMap<>();
        this.amountCollected = 0;
    }

    @Override
    public String toString()
    {
        return String.format("Toll ID : %s\nCash to be Paid : %s\nAmount Collected : %f\nVehicles Passed :\n%s",tollId,cashToBePaid,amountCollected,vehiclesPassed);
    }
}
