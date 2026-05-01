import java.time.LocalDateTime;

public interface FeeCalculatingStrategy {
    public float calculateCost(SpotType spotType, LocalDateTime entryTime, LocalDateTime exitTime);
}
