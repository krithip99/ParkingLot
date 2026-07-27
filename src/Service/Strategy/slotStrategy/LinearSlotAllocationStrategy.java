package Service.Strategy.slotStrategy;

import Entity.Constants.ParkingType;
import Entity.Constants.SlotStatus;
import Entity.Floor;
import Entity.ParkingLot;
import Entity.Slot;
import Entity.Vehicle;
import Exception.SlotNotFoundException;

import java.util.List;

public class LinearSlotAllocationStrategy implements SlotAllocationStrategy{

    @Override
    public Slot findSlot(Vehicle vehicle, ParkingLot parkingLot, ParkingType parkingType) {
        List<Floor> floors = parkingLot.getFloors();
        for(Floor floor : floors){
            for(Slot slot : floor.getSlots()){
                if(slot.getSlotStatus() == SlotStatus.AVAILABLE && slot.getParkingType() == parkingType && slot.getSlotType() == vehicle.getVehicleType()){
                    return slot;
                }
            }
        }
        throw new SlotNotFoundException("No Slots available.");
    }
}
