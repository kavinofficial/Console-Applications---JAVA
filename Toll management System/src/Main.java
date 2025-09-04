import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static Toll[] tolls;
    public static HashMap<String , Vehicle> vehicles = new HashMap<>();

    public static void processJourney(String vehicleId , String vehicleType , boolean isVip , int st , int end)
    {
        Vehicle vehicle;
        if(vehicles.containsKey(vehicleId))
            vehicle = vehicles.get(vehicleId);
        else
            vehicle = new Vehicle(vehicleId , vehicleType , isVip);

        int i=st;
        int step = (end > st) ? 1 : -1;
        while(true)
        {
            double amt = (isVip)?(tolls[i].cashToBePaid - (tolls[i].cashToBePaid * 20/100)):tolls[i].cashToBePaid;
            if(tolls[i].vehiclesPassed.containsKey(vehicleId))
                tolls[i].vehiclesPassed.get(vehicleId).amountPaid+=amt;
            else
                tolls[i].vehiclesPassed.put(vehicleId , new Vehicle(vehicleId , vehicleType , isVip , amt));
            vehicle.amountPaid+=amt;
            tolls[i].amountCollected+=amt;
            System.out.println("Vehicle : "+vehicleId+" paid Rs."+tolls[i].cashToBePaid+" in the tollbooth ID : "+tolls[i].tollId);
            if(i == end)
                break;
            i+=step;
        }
        vehicles.put(vehicleId , vehicle);
    }
    public static void printTolls()
    {
        for(Toll toll : tolls)
        {
            System.out.println(toll+"\n");
        }
    }
    public static void printVehicles()
    {
        for(Vehicle vehicle : vehicles.values())
        {
            System.out.println(vehicle+"\n");
        }
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int numberOfTolls = 5;
        tolls = new Toll[numberOfTolls];
        for(int i=0 ; i<numberOfTolls ; i++)
        {
            tolls[i] = new Toll("T"+(i+1) , 100);
        }

        while(true)
        {
            System.out.println("Toll Management System :");
            System.out.println("1. Process Journey");
            System.out.println("2. Display Toll Details");
            System.out.println("3. Display Vehicle Details");
            System.out.println("4. Find shortest route and calculate toll");

            int choice = s.nextInt();
            s.nextLine();
            switch (choice)
            {
                case 1:
                    System.out.println("Enter vehicle Id :");
                    String vehicleId = s.nextLine();
                    System.out.println("Enter the type of vehicle [Car/Bike] :");
                    String vehicleType = s.nextLine();
                    System.out.println("Is a VIP [Yes/No] ?");
                    boolean isVip = s.nextLine().equalsIgnoreCase("yes");
                    System.out.println("Enter start point : [1 to "+numberOfTolls+"]");
                    int st = s.nextInt()-1;
                    System.out.println("Enter end point : [1 to "+numberOfTolls+"]");
                    int end = s.nextInt()-1;
                    processJourney(vehicleId , vehicleType , isVip , st , end);
                    break;
                case 2:
                    printTolls();
                    break;
                case 3:
                    printVehicles();
                    break;
                case 5:
                    return;
            }
        }
    }
}