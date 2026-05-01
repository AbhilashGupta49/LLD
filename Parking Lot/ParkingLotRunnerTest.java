import org.testng.annotations.Test;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.Queue;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNull;

public class ParkingLotRunnerTest {

    @Test
    public void createParkingLot_addSpots_createTickets_calculateCosts() {
        Queue<ParkingSpot> small = new LinkedList<>();
        Queue<ParkingSpot> medium = new LinkedList<>();
        Queue<ParkingSpot> large = new LinkedList<>();

        small.add(new ParkingSpot(1, SpotType.SMALL));
        small.add(new ParkingSpot(2, SpotType.SMALL));
        medium.add(new ParkingSpot(3, SpotType.MEDIUM));
        large.add(new ParkingSpot(4, SpotType.LARGE));

        ParkingLot lot = new ParkingLot(small, medium, large);
        SpotBookingStrategy spotBookingStrategy = new SmallestFitSpotBookingStrategy(lot);
        FeeCalculatingStrategy feeCalculatingStrategy = new HourlyFlatFeeCalculatingStrategy(5, 10, 20);
        Gate gate = new Gate(spotBookingStrategy, feeCalculatingStrategy);

        Vehicle v1 = new Vehicle("ABC-1", VehicleType.BIKE);
        Vehicle v2 = new Vehicle("XYZ-9", VehicleType.CAR);
        Vehicle v3 = new Vehicle("XYZ-1", VehicleType.CAR);
        Vehicle v4 = new Vehicle("XYZ-2", VehicleType.CAR);

        Ticket ticket1 = gate.enterVehicle(v1, LocalDateTime.now().minusMinutes(61));
        Ticket ticket2 = gate.enterVehicle(v2, LocalDateTime.now().minusMinutes(59));
        Ticket ticket3 = gate.enterVehicle(v3, LocalDateTime.now().minusMinutes(360));
        float cost1 = gate.exitVehicle(ticket1, LocalDateTime.now());
        Ticket ticket4 = gate.enterVehicle(v4, LocalDateTime.now().minusMinutes(100));
        assertNull(ticket4);
        float cost2 = gate.exitVehicle(ticket2, LocalDateTime.now());
        Ticket ticket5 = gate.enterVehicle(v4, LocalDateTime.now().minusMinutes(100));
        float cost3 = gate.exitVehicle(ticket3, LocalDateTime.now());
        float cost5 = gate.exitVehicle(ticket5, LocalDateTime.now());



        assertEquals(cost1, 10.0, 1e-6);
        assertEquals(cost2, 10.0, 1e-6);
        assertEquals(cost3, 120.0, 1e-6);
        assertEquals(cost5, 20.0, 1e-6);
    }
}

