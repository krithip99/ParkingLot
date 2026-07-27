package Entity;

import Entity.Constants.FloorStatus;
import Entity.Constants.ParkingType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Floor extends BaseEntity{
    private final int floorNumber;
    private final List<Slot> slots;
    private FloorStatus floorStatus;

    public Floor(int id, String createdBy, LocalDateTime createdAt, LocalDateTime updatedAt, int floorNumber, List<Slot> slots) {
        super(id, createdBy, createdAt, updatedAt);
        this.floorNumber = floorNumber;
        this.slots = slots;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public List<Slot> getSlots() {
        return slots;
    }

    public FloorStatus getFloorStatus() {
        return floorStatus;
    }
}
