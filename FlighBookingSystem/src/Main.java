import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static Flight[] flights = {
            new Flight(1, "Air India"),
            new Flight(2, "Qatar Airways"),
            new Flight(3, "Ethihad Airways")
    };
    public static int id = 0;
    public static HashMap<String , Integer> idToFlight = new HashMap<>();
    public static void display()
    {
        for(int i=0 ; i<flights.length ; i++)
        {
            Flight flight = flights[i];
            System.out.printf("%-15s %-15s %-15s %-15s %-15s\n" , "Flight ID" , "Flight Name" , "Seats" , "price" , "Earnings");
            System.out.printf("%-15d %-15s %-15d %-15d %-15f\n" , flight.flightId , flight.flightName , flight.availableSeats , flight.ticketPrice , flight.totalEarnings);

            if(flight.passengers.isEmpty())
                continue;

            System.out.printf("%-15s %-15s %-15s %-15s %-15s %-15s %-20s\n" , "PassengerId ID" , "Ticket ID" , "Passenger name" , "Age" , "Gender" , "Number of seats booked" , "Amount Paid");
            for(Passenger passenger : flight.passengers.values())
            {
                System.out.printf("%-15s %-15s %-15s %-15d %-15c %-15d %-20f\n" , passenger.passengerId , passenger.ticketId , passenger.passengerName , passenger.age , passenger.gender , passenger.numberOfSeats , passenger.amountPaid);
            }
        }
    }
    public static void bookSeat(int flight , String name , int age , char gender , int numberOfSeats)
    {
        if(flights[flight].availableSeats == 0)
        {
            System.out.println("Tickets are full");
            return;
        }
        int price = flights[flight].ticketPrice * numberOfSeats;
        flights[flight].passengers.put("T"+(++id) , new Passenger("P"+id , "T"+id , name , age , gender , numberOfSeats , price));
        idToFlight.put("T"+id , flight);
        System.out.println("Ticket ID : T"+id+" booked successfully!!");
        flights[flight].availableSeats-=numberOfSeats;
        flights[flight].ticketPrice+=(200 * numberOfSeats);
        flights[flight].totalEarnings+=price;
    }
    public static void cancelTicket(String ticketId)
    {
        if(!idToFlight.containsKey(ticketId))
        {
            System.out.println("Ticket with ID : "+ticketId+" not found!!");
            return;
        }
        int flight = idToFlight.get(ticketId);
        Passenger passenger = flights[flight].passengers.get(ticketId);
        flights[flight].passengers.remove(ticketId);
        System.out.println("Ticket ID : "+ticketId+" is cancelled !!");
        flights[flight].totalEarnings-=(passenger.amountPaid);
        System.out.println("Amount of Rs."+passenger.amountPaid+" is refunded to the passenger with ID : "+passenger.passengerId);
        flights[flight].ticketPrice-=(200 * passenger.numberOfSeats);
        flights[flight].availableSeats+=passenger.numberOfSeats;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        while(true)
        {
            System.out.println("Flight Ticket Booking System");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Display flight details with passengers");
            System.out.println("4. Exit");
            int choice = s.nextInt();
            switch (choice)
            {
                case 1:
                    System.out.println("Select the Flight...");
                    System.out.println("1 -> Air India");
                    System.out.println("2 -> Qatar Airways");
                    System.out.println("3 -> Ethihad Airways");
                    int flight = s.nextInt();
                    if(flight < 1 || flight > 3)
                    {
                        System.out.println("Illegal entry !!");
                        break;
                    }
                    s.nextLine();
                    System.out.println("Enter your name : ");
                    String name = s.nextLine();
                    System.out.println("Enter your age : ");
                    int age = s.nextInt();
                    System.out.println("Select your gender [M/F] : ");
                    char gender = s.next().toUpperCase().charAt(0);
                    System.out.println("Number of seats to book : ");
                    int numberOfSeats = s.nextInt();
                    bookSeat(flight-1 , name , age , gender, numberOfSeats);
                    break;
                case 2:
                    s.nextLine();
                    System.out.println("Enter Ticket ID : ");
                    String ticketId = s.nextLine();
                    cancelTicket(ticketId);
                    break;
                case 3:
                    display();
                    break;
                case 4:
                    return;

            }
        }
    }
}