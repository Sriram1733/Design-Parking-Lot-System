import vehiclePackage.Vehicle;

import java.util.*;

public class ParkingLot {
    private final List<Floor> floors;
    private static ParkingLot instance;
    private final Map<String, Ticket> activeTickets;

    private ParkingLot() {
        floors = new ArrayList<>();
        activeTickets = new HashMap<>();
    }

    public static ParkingLot getInstance() {
        if(instance == null) {
            instance = new ParkingLot();
        }
        return instance;
    }

    public void addLevel(Floor floor) {
        floors.add(floor);
    }

    public void parkVehicle(int floorNo, Vehicle vehicle) {
        for (Floor floor : floors) {
            if (floor.getFloorNo() == floorNo) {
                ParkingSpot spot = floor.getAvailableSpot(vehicle);
                if (spot != null) {
                    spot.park(vehicle);
                    String ticketId = UUID.randomUUID().toString();
                    Ticket ticket = new Ticket(ticketId, vehicle, floorNo, spot.getSpotNumber());
                    activeTickets.put(vehicle.getLicense(), ticket);
                    System.out.println(vehicle.getVehicleType() + " Vehicle parked. Ticket ID: " + ticketId);
                    return;
                }
            }
        }
        System.out.println("No space available on floor " + floorNo + " for vehicle type " + vehicle.getVehicleType());
    }

    public void unParkVehicle(String license) {
        Ticket ticket = activeTickets.remove(license);
        if (ticket == null) {
            System.out.println("No active ticket found for license: " + license);
            return;
        }

        for (Floor floor : floors) {
            if (floor.getFloorNo() == ticket.getFloorNo()) {
                ParkingSpot spot = floor.findSpotByLicense(license);
                if (spot != null) {
                    spot.unPark();
                    long hours = ticket.getParkingDurationInHours();
                    double fare = calculateFare(ticket.getVehicle().getVehicleType(), hours);
                    System.out.println("Vehicle " + license + " unParked. Duration: " + hours + " hrs, Fare: ₹" + fare);
                    return;
                }
            }
        }
        System.out.println("Vehicle not found in parking spots for license: " + license);
    }

    private double calculateFare(vehiclePackage.VehicleType type, long hours) {
        return switch (type) {
            case MOTORCYCLE -> hours * 10;
            case CAR -> hours * 20;
            case TRUCK -> hours * 30;
        };
    }

    public void displayFloorSpots() {
        System.out.println();
        for (Floor floor : floors) {
            System.out.println("--------------- Floor " + floor.getFloorNo() + " ---------------");
            floor.displaySlots();
        }
        System.out.println();
    }
}
