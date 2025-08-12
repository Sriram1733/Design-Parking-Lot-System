import vehiclePackage.Vehicle;

public class Ticket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final int floorNo;
    private final int spotNo;
    private final long startTime;


    public Ticket(String ticketId, Vehicle vehicle, int floorNo, int spotNo) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.floorNo = floorNo;
        this.spotNo = spotNo;
        this.startTime = System.currentTimeMillis();
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getFloorNo() {
        return floorNo;
    }

    public int getSpotNo() {
        return spotNo;
    }

    public long getStartTime() {
        return startTime;
    }

    public long getParkingDurationInHours() {
        long millis = System.currentTimeMillis() - startTime;
        return Math.max(1, millis / (1000 * 60 * 60)); // Minimum 1 hour charge
    }
}
