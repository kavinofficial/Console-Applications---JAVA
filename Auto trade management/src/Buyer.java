import java.util.*;

public class Buyer {
    private String buyerId;
    private String buyerName;
    private List<Car> carsBought;
    public Buyer(String buyerId , String buyerName)
    {
        this.buyerId = buyerId;
        this.buyerName = buyerName;
        this.carsBought = new ArrayList<>();
    }
    private Map<String , Car> getCarsList()
    {
        return Car.carsAvailableForPurchase();
    }

    public void listCarsAvailable()
    {
        boolean isPrint = false;
        for(Car c : getCarsList().values())
        {
            if(c.isAvailableToTestDrive() || c.isSold())
            {
                continue;
            }
            if(!isPrint)
            {
                System.out.println("Car details :");
            }
            isPrint = true;
            System.out.println("Car Id : "+c.getCarId());
            System.out.println("Car make : "+c.getMake());
            System.out.println("Car condition : "+c.getCondition());
            System.out.println("Car Year : "+c.getYear());
            System.out.println();
        }
        if(!isPrint)
        {
            System.out.println("No cars are available");
        }
    }

    public void displayReport()
    {
        if(carsBought.isEmpty())
        {
            System.out.println("No purchase found");
            return;
        }
        System.out.println("Purchase history :");
        for(Car c : carsBought)
        {
            System.out.println("Car ID "+c.getCarId());
            System.out.println("Car bought from "+c.getSellerName());
            System.out.println("Car Price : "+c.getPrice());
            System.out.println("Car bought On : "+c.getBoughtDate());
        }
    }

    public void buy(Car c)
    {
        if(c.isAvailableToTestDrive() || c.isSold())
        {
            System.out.println("Car "+c.getCarId()+" is not available to buy");
            return;
        }
        c.setIsSold(true);
        c.setBoughtDate(new Date());
        carsBought.add(c);
        c.setCurrentOwner(this);
        Car.addCarsAvailableForPurchase(c);
    }

    public void bookTestDrive(Car c)
    {
        if(c.isAvailableToTestDrive() && c.isSold())
        {
            System.out.println("Car not available !");
            return;
        }
        c.setTestDrive(true);
        System.out.println("Car ID :"+c.getCarId()+" is booked for test drive!");
        Car.addCarsAvailableForPurchase(c);
    }
    public void endTestDrive(Car c)
    {
        if(!c.isAvailableToTestDrive())
        {
            System.out.println("Car not available!");
        }

        c.setTestDrive(false);
        System.out.println("Car ID :"+c.getCarId()+" has ended test drive!");
        Car.addCarsAvailableForPurchase(c);
    }
}
