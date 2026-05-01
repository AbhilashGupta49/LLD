import java.time.LocalDateTime;
import java.util.Queue;

public class SmallestFitSpotBookingStrategy implements SpotBookingStrategy {

    private final ParkingLot parkingLotAccessor;

    SmallestFitSpotBookingStrategy(ParkingLotAccessor parkingLotAccessor) {
        this.parkingLotAccessor = (ParkingLot) parkingLotAccessor;
    }

    @Override
    public ParkingSpot reserveSpot(Vehicle vehicle, LocalDateTime entryTime) {
        SpotType spotType = switch (vehicle.getVehicleType()) {
            case VehicleType.BIKE -> SpotType.SMALL;
            case VehicleType.CAR -> SpotType.MEDIUM;
            case VehicleType.TRUCK -> SpotType.LARGE;
        };

        Queue<ParkingSpot> availableSpots = null;

        if(spotType == SpotType.SMALL) {
            availableSpots = parkingLotAccessor.getAvailableSpots(spotType);
            if(availableSpots.isEmpty()) {
                spotType = SpotType.MEDIUM;
            }
        }

        if(spotType == SpotType.MEDIUM) {
            availableSpots = parkingLotAccessor.getAvailableSpots(spotType);
            if(availableSpots.isEmpty()) {
                spotType = SpotType.LARGE;
            }
        }

        if(spotType == SpotType.LARGE) {
            availableSpots = parkingLotAccessor.getAvailableSpots(spotType);
            if(availableSpots.isEmpty()) {
                return null;
            }
        }

        ParkingSpot parkingSpot = availableSpots.remove();
        parkingSpot.reserve();
        return parkingSpot;
    }

    @Override
    public void unreserveSpot(ParkingSpot parkingSpot) {
        parkingSpot.unreserve();
        SpotType spotType = parkingSpot.getSpotType();
        Queue<ParkingSpot> availableSpots = parkingLotAccessor.getAvailableSpots(spotType);
        availableSpots.add(parkingSpot);
    }
}
