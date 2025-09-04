public class Vehicle {
    String vehicleId;
    String vehicleType;
    boolean isVip;
    double amountPaid;

    public Vehicle(String vehicleId, String vehicleType , boolean isVip) {
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.isVip = isVip;
        this.amountPaid = 0;
    }
    public Vehicle(String vehicleId, String vehicleType , boolean isVip , double amountPaid) {
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.isVip = isVip;
        this.amountPaid = amountPaid;
    }

    @Override
    public String toString()
    {
        return String.format("Vehicle Id : %s\nVehicle Type : %s\nVip-Pass : %b\nAmount paid : %f",vehicleId,vehicleType,isVip,amountPaid);
    }
}
