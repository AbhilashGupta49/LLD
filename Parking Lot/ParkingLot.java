import java.util.Queue;

public class ParkingLot implements ParkingLotAccessor {

    private final Queue<ParkingSpot> availableSmallSpots;
    private final Queue<ParkingSpot> availableMediumSpots;
    private final Queue<ParkingSpot> availableLargeSpots;

    public ParkingLot(Queue<ParkingSpot> availableSmallSpots, Queue<ParkingSpot> availableMediumSpots, Queue<ParkingSpot> availableLargeSpots) {
        this.availableSmallSpots = availableSmallSpots;
        this.availableMediumSpots = availableMediumSpots;
        this.availableLargeSpots = availableLargeSpots;
    }

    public Queue<ParkingSpot> getAvailableSpots(SpotType spotType) {
        return switch (spotType) {
            case SpotType.LARGE -> availableLargeSpots;
            case SpotType.MEDIUM -> availableMediumSpots;
            case SpotType.SMALL -> availableSmallSpots;
        };
    }

    public Queue<ParkingSpot> getAvailableMediumSpots() {
        return availableMediumSpots;
    }

    public Queue<ParkingSpot> getAvailableLargeSpots() {
        return availableLargeSpots;
    }
}
