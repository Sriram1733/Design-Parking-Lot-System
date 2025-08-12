import vehiclePackage.Car;
import vehiclePackage.MotorCycle;
import vehiclePackage.Truck;

public class DesignParkingLot {
    public static void main(String[] args) {
        System.out.println("Design a Parking Lot System\n");

        ParkingLot parkingLot = ParkingLot.getInstance();

        // Add NumberOfSpots in the Floors
        parkingLot.addLevel(new Floor(1,10));
        parkingLot.addLevel(new Floor(2,8));

        // vehicles
        MotorCycle motorCycle = new MotorCycle("MC0534");
        Car car = new Car("CR0512");
        Truck truck = new Truck("TR0567");

        // Park the vehicles
        parkingLot.parkVehicle(1,motorCycle);
        parkingLot.parkVehicle(1,car);
        parkingLot.parkVehicle(2,truck);

        // display vehicles
        parkingLot.displayFloorSpots();

        // unParked vehicles
        parkingLot.unParkVehicle("CR0512");

        // display vehicles
        parkingLot.displayFloorSpots();

    }
}