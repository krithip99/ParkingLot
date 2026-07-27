package Entity;

import Entity.Constants.ParkingType;

import java.time.LocalDateTime;

public class Ticket extends BaseEntity{
    private final LocalDateTime entryTime;
    private Slot slot;
    private Vehicle vehicle;

    public Ticket(int id, String createdBy, LocalDateTime createdAt, LocalDateTime updatedAt, LocalDateTime entryTime) {
        super(id, createdBy, createdAt, updatedAt);
        this.entryTime = entryTime;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public Slot getSlot() {
        return slot;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}
