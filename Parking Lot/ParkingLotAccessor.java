import java.util.Queue;

public interface ParkingLotAccessor {
    public Queue<ParkingSpot> getAvailableSpots(SpotType spotType);
}
