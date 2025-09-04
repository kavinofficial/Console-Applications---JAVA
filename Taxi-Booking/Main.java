import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static List<Taxi> taxies = new ArrayList<>();
    public static int totBookings = 0;

    public static void displayDetails()
    {
        for(Taxi taxi : taxies)
        {
            System.out.println("Taxi Id : "+taxi.taxiId);
            System.out.println("Total Earnings : "+taxi.revenue);
            System.out.printf("%-10s %-10s %-10s %-10s %-10s %-10s\n","Booking Id" , "Source" , "Destination" , "From-Time" , "To-Time" , "Charge for ride");
            for(Booking booking : taxi.bookings)
            {
                System.out.printf("%-10d %-10c %-10c %-10d %-10d %-10f\n",booking.bookingId , booking.from , booking.to , booking.fromTime , booking.toTime , booking.chargeForRide);
            }
        }
    }

    public static boolean isAvailable(Taxi taxi , int time)
    {
        return taxi.bookings.isEmpty() || taxi.bookings.getLast().toTime <= time;
    }

    public static void bookRide(char from, char to, int time) {
        int index = -1;
        int dist = 6;
        for (int i = 0; i < taxies.size(); i++) {
            Taxi taxi = taxies.get(i);
            if (!isAvailable(taxi , time))
                continue;
            if (dist >= Math.abs(taxi.currentPos - from)) {
                if (index == -1) {
                    index = i;
                    dist = Math.abs(taxi.currentPos - from);
                    continue;
                }
                Taxi prev = taxies.get(index);
                if (dist > Math.abs(taxi.currentPos-from) || (dist == Math.abs(taxi.currentPos - from) && prev.revenue > taxi.revenue)) {
                    dist = Math.abs(taxi.currentPos - from);
                    index = i;
                }
            }
        }
        if(index == -1){
            System.out.println("No Taxi is available");
            return;
        }
        double charge = 0;
        int d = Math.abs(to - from) * 15;
        if (d >= 5) {
            charge = 100;
        }
        int rem = d- 5;
        charge += (rem * 10);
        taxies.get(index).bookings.add(new Booking(++totBookings, from, to, time, time + Math.abs(to - from), charge));
        taxies.get(index).revenue+=charge;
        taxies.get(index).currentPos=to;
        System.out.println("Taxi " + (index+1) + " booked successfully");
        System.out.println(taxies.get(index));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of taxis");
        int numberOfTaxis = sc.nextInt();
        for (int i = 0; i < numberOfTaxis; i++) {
            taxies.add(new Taxi(i + 1, 'a', 0.0));
        }

        outer: while (true) {
            System.out.println("1. Book ride");
            System.out.println("2. View Bookings");
            System.out.println("3. Quit");
            int s = sc.nextInt();
            switch (s) {
                case 1:
                    System.out.println("Enter boarding point : ");
                    char from = sc.next().toLowerCase().charAt(0);
                    System.out.println("Enter dropping point : ");
                    char to = sc.next().toLowerCase().charAt(0);
                    System.out.println("Enter boarding time : ");
                    int time = sc.nextInt();
                    bookRide(from, to, time);
                    break;

                case 2:
                    displayDetails();
                    break;

                case 3:
                    break outer;

                default:
                    System.out.println("Choose a valid option");
            }
        }
        sc.close();
    }
}
