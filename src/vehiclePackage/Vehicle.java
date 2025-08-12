package vehiclePackage;

public abstract class Vehicle {
    protected String license;
    protected VehicleType vehicleType;

    public Vehicle(String license, VehicleType vehicleType) {
        this.license = license;
        this.vehicleType = vehicleType;
    }

    public String getLicense() {
        return license;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}
