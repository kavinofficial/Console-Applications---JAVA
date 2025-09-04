public class Main {
    public static void main(String[] args) {
        Car c1 = new Car("c1","make1" , "newModel","2015","Good",200000);
        Car c2 = new Car("c2","make2" , "ZX","2020","Great",400000);
        Seller seller = new Seller("seller1","Iam Seller");
        seller.sellCar(c1);
        seller.sellCar(c2);

        Buyer buyer1 = new Buyer("buyer1","Buyer");
        Buyer buyer2 = new Buyer("buyer2","Buyer2");
        buyer1.listCarsAvailable();
        buyer1.bookTestDrive(c1);
        buyer2.buy(c1);
        buyer2.listCarsAvailable();
    }
}