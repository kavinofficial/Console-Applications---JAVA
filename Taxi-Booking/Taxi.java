import java.util.ArrayList;
import java.util.List;

public class Taxi {
    int taxiId;
    char currentPos;
    double revenue;
    List<Booking> bookings = new ArrayList<>();

    public Taxi(int taxiId, char currentPos, double revenue) {
        this.taxiId = taxiId;
        this.currentPos = currentPos;
        this.revenue = revenue;
    }
    @Override
    public String toString()
    {
        return "Taxi Id : "+taxiId+" Current Pos : "+currentPos+" Revenue : "+revenue;
    }
}
