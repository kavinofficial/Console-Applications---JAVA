public class Passenger {
    String passengerId;
    String ticketId;
    String passengerName;
    int age;
    char gender;
    int numberOfSeats;
    double amountPaid;

    public Passenger(String passengerId, String ticketId, String passengerName, int age, char gender , int numberOfSeats , double amountPaid) {
        this.passengerId = passengerId;
        this.ticketId = ticketId;
        this.passengerName = passengerName;
        this.age = age;
        this.gender = gender;
        this.numberOfSeats = numberOfSeats;
        this.amountPaid = amountPaid;
    }
}
