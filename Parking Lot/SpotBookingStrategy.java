import java.time.LocalDateTime;

public interface SpotBookingStrategy {
    public ParkingSpot reserveSpot(Vehicle vehicle, LocalDateTime entryTime);
    public void unreserveSpot(ParkingSpot parkingSpot);
}
