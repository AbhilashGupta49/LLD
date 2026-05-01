import java.time.LocalDateTime;

public class Gate {

    private final SpotBookingStrategy spotBookingStrategy;
    private final FeeCalculatingStrategy feeCalculatingStrategy;

    Gate(SpotBookingStrategy spotBookingStrategy, FeeCalculatingStrategy feeCalculatingStrategy) {
        this.spotBookingStrategy = spotBookingStrategy;
        this.feeCalculatingStrategy = feeCalculatingStrategy;
    }

    public Ticket enterVehicle(Vehicle vehicle, LocalDateTime entryTime) {
        ParkingSpot parkingSpot = spotBookingStrategy.reserveSpot(vehicle, entryTime);

        if(parkingSpot == null) {
            System.out.println("Entry denied to " + vehicle.getVehicleId());
            return null;
        }
        System.out.println("Entry successful for " + vehicle.getVehicleId());
        return new Ticket(vehicle, parkingSpot, entryTime);
    }

    public float exitVehicle(Ticket ticket, LocalDateTime exitTime) {
        spotBookingStrategy.unreserveSpot(ticket.getParkingSpot());
        float cost = feeCalculatingStrategy.calculateCost(ticket.getParkingSpot().getSpotType(), ticket.getEntryTime(), exitTime);
        ticket.setCost(cost);
        ticket.setExitTime(exitTime);
        System.out.println("Cost for " + ticket.getVehicle().getVehicleId() + " in parking spot " + ticket.getParkingSpot().getSpotId() + " is " + cost);
        return cost;
    }
}
