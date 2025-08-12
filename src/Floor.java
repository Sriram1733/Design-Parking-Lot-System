import vehiclePackage.Vehicle;
import vehiclePackage.VehicleType;

import java.util.ArrayList;
import java.util.List;

public class Floor {
    private final int floorNo;
    private final int numberOfSpots;
    private final List<ParkingSpot> parkingSpots;

    public Floor(int floorNo, int numberOfSpots) {
        this.floorNo = floorNo;
        this.numberOfSpots = numberOfSpots;
        parkingSpots = new ArrayList<>();

        int bikeSpots = (int) (0.50 * numberOfSpots);
        int carSpots = (int) (0.40 * numberOfSpots);

        for(int i=1;i<=bikeSpots;i++) {
            parkingSpots.add(new ParkingSpot(i, VehicleType.MOTORCYCLE));
        }

        for(int i=(bikeSpots+1);i<=(bikeSpots+carSpots);i++) {
            parkingSpots.add(new ParkingSpot(i, VehicleType.CAR));
        }

        for(int i=(bikeSpots+carSpots+1);i<=numberOfSpots;i++) {
            parkingSpots.add(new ParkingSpot(i, VehicleType.TRUCK));
        }
    }

    public ParkingSpot getAvailableSpot(Vehicle vehicle) {
        for (ParkingSpot spot : parkingSpots) {
            if (!spot.isOccupied() && spot.getVehicleType() == vehicle.getVehicleType()) {
                return spot;
            }
        }
        return null;
    }

    public ParkingSpot findSpotByLicense(String license) {
        for (ParkingSpot spot : parkingSpots) {
            if (spot.isOccupied() && spot.getParkedVehicle() != null &&
                    spot.getParkedVehicle().getLicense().equals(license)) {
                return spot;
            }
        }
        return null;
    }

    public int getFloorNo() {
        return floorNo;
    }

    public void displaySlots() {
        for (ParkingSpot spot : parkingSpots) {
            if (spot.isOccupied()) {
                System.out.println("Spot " + spot.getSpotNumber() +
                        " is occupied by: " + spot.getParkedVehicle().getLicense());
            } else {
                System.out.println("Spot " + spot.getSpotNumber() + " is available");
            }
        }
    }
}
