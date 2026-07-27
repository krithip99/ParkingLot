package Service.Strategy.slotStrategy;

import Entity.Constants.ParkingType;
import Entity.ParkingLot;
import Entity.Slot;
import Entity.Vehicle;

public interface SlotAllocationStrategy {
    Slot findSlot(Vehicle vehicle, ParkingLot parkingLot, ParkingType parkingType);
}
