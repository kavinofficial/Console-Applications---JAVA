import java.util.ArrayList;
import java.util.List;

public class Seller {
    private String sellerId;
    private String sellerName;
    private List<Car> carsSold;
    private List<Car> toSell;

    public Seller(String sellerId , String sellerName)
    {
        this.sellerId = sellerId;
        this.sellerName = sellerName;
        this.carsSold = new ArrayList<>();
        this.toSell = new ArrayList<>();
    }
    private void addToCarsAvailable(Car c)
    {
        Car.carsAvailableForPurchase.put(c.getCarId(),c);
    }
    public void sellCar(Car c)
    {
        toSell.add(c);
        addToCarsAvailable(c);
        c.addSellerDetails(this);
        System.out.println("Car added to the selling page");
    }

    public String getSellerName() {
        return sellerName;
    }

    public void setSellerName(String sellerName) {
        this.sellerName = sellerName;
    }

    public String getSellerId() {
        return sellerId;
    }

    public void setSellerId(String sellerId) {
        this.sellerId = sellerId;
    }

    public List<Car> getCarsSold() {
        return carsSold;
    }

    public void setCarsSold(List<Car> carsSold) {
        this.carsSold = carsSold;
    }

    public List<Car> getToSell() {
        return toSell;
    }

    public void setToSell(List<Car> toSell) {
        this.toSell = toSell;
    }
}
