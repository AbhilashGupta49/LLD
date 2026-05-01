public class ParkingSpot {
    private final SpotType spotType;
    private final int spotId;
    private boolean isReserved;

    ParkingSpot(int spotId, SpotType spotType) {
        this.spotType = spotType;
        this.spotId = spotId;
    }

    public boolean isReserved() {
        return isReserved;
    }

    public void unreserve() {
        isReserved = false;
    }

    public void reserve() {
        isReserved = true;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public int getSpotId() {
        return spotId;
    }
}
