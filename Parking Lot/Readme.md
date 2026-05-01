
Entities
- Lot
    - Spots
        - Spot
            - spotType
            - spotId
            - isBooked
    - availableSlotSmall
    - availableSlotMedium
    - availableSlotLarge
    - Gate
        - enterVehicle(Vehicle): ticket
        - exitVehicle(Ticket, exitTime): cost

- Vehicle
    - vehicleType
    - vehicleId

- Ticket
    - vehicleId
    - vehicleType
    - spotId
    - entryTime
    - exitTime
    - cost

Logic Classes
- SpotBookingStrategy
    - reserveSpot(Vehicle, entryTime)
    - unreserveSpot(ParkingSpot)
- FeeCalculatingStrategy
    - calculateCost(ticket): float

Startup
- ParkingLotRunner
    - main

Find empty spot that fits vehicle and book slot
Calculate cost on exit and release slot