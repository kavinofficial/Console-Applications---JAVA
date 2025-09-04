import java.util.HashMap;

public class Flight {
    int flightId;
    String flightName;
    int availableSeats = 50;
    int ticketPrice = 5000;
    double totalEarnings = 0;
    HashMap<String ,Passenger> passengers = new HashMap<>();

    public Flight(int flightId, String flightName) {
        this.flightId = flightId;
        this.flightName = flightName;
    }
}
