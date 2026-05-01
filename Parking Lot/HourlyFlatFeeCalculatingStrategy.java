import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyFlatFeeCalculatingStrategy implements FeeCalculatingStrategy {
    private final float smallSpotCost;
    private final float mediumSpotCost;
    private final float largeSpotCost;

    public HourlyFlatFeeCalculatingStrategy(float smallSpotCost, float mediumSpotCost, float largeSpotCost) {
        this.smallSpotCost = smallSpotCost;
        this.mediumSpotCost = mediumSpotCost;
        this.largeSpotCost = largeSpotCost;
    }

    @Override
    public float calculateCost(SpotType spotType, LocalDateTime entryTime, LocalDateTime exitTime) {
        float spotCost = switch(spotType) {
            case SpotType.LARGE -> largeSpotCost;
            case SpotType.MEDIUM -> mediumSpotCost;
            case SpotType.SMALL -> smallSpotCost;
        };
        int roundedUpHours = getRoundedUpHours(entryTime, exitTime);
        return spotCost * roundedUpHours;
    }

    private int getRoundedUpHours(LocalDateTime entryTime, LocalDateTime exitTime) {
        Duration duration = Duration.between(entryTime, exitTime);
        return (int) Math.ceil(duration.toSeconds() / 3600.0);
    }
}
