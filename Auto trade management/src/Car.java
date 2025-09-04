import javax.xml.crypto.Data;
import java.util.*;

public class Car {
    public static Map<String , Car> carsAvailableForPurchase = new HashMap<>();
    private String carId;
    private String make;
    private String model;
    private String year;
    private String condition;
    private double price;
    private boolean sold;
    private boolean availableToTestDrive;
    private Seller boughtFrom;
    private Date boughtDate;
    private Buyer currentOwner;

    public Car(String carId, String make, String model, String year, String condition, double price) {
        this.carId = carId;
        this.make = make;
        this.model = model;
        this.year = year;
        this.condition = condition;
        this.price = price;
        this.sold = false;
        this.availableToTestDrive = false;
        this.boughtFrom = null;
        this.currentOwner = null;
    }

    public static Map<String , Car> carsAvailableForPurchase() {
        return carsAvailableForPurchase;
    }

    public String getSellerName()
    {
        return boughtFrom.getSellerName();
    }

    public void addSellerDetails(Seller s)
    {
        boughtFrom = s;
    }
    public Date getBoughtDate()
    {
        return boughtDate;
    }

    public void setBoughtDate(Date boughtDate) {
        this.boughtDate = boughtDate;
    }

    public static void addCarsAvailableForPurchase(Car c)
    {
        carsAvailableForPurchase.put(c.carId, c);
    }

    public boolean isAvailableToTestDrive() {
        return availableToTestDrive;
    }
    public boolean isSold() {
        return sold;
    }

    public void setTestDrive(boolean testDrive) {
        this.availableToTestDrive = testDrive;
    }

    public void setIsSold(boolean sold) {
        this.sold = sold;
    }

    public void setCurrentOwner(Buyer b)
    {
        this.currentOwner = b;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getCarId() {
        return carId;
    }

    public void setCarId(String carId) {
        this.carId = carId;
    }

    public boolean canBook()
    {
        return sold && availableToTestDrive;
    }
}
