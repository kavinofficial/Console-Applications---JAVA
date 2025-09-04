public class Booking {
    int bookingId;
    char from;
    char to;
    int fromTime;
    int toTime;
    int taxiId;
    double chargeForRide;

    public Booking(int bookingId, char from, char to , int fromTime , int toTime, double chargeForRide) {
        this.bookingId = bookingId;
        this.from = from;
        this.to = to;
        this.fromTime = fromTime;
        this.toTime = toTime;
        this.chargeForRide = chargeForRide;
    }
    @Override
    public String toString()
    {
        return "Booking ID : "+bookingId+" From : "+from+" To : "+to+" From Time : "+fromTime+" To Time : "+toTime+" Charge : "+chargeForRide+"\n";
    }
}
