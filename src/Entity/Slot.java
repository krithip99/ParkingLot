package Entity;

import Entity.Constants.ParkingType;
import Entity.Constants.SlotStatus;
import Entity.Constants.VehicleType;

import java.time.LocalDateTime;

public class Slot extends BaseEntity{
    private int slotNumber;
    private VehicleType slotType;
    private SlotStatus slotStatus;
    private ParkingType parkingType;

    public Slot(int id, String createdBy, LocalDateTime createdAt, LocalDateTime updatedAt) {
        super(id, createdBy, createdAt, updatedAt);
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public VehicleType getSlotType() {
        return slotType;
    }

    public SlotStatus getSlotStatus() {
        return slotStatus;
    }

    public ParkingType getParkingType() {
        return parkingType;
    }
}
