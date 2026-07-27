package Entity;

import Entity.Constants.ParkingType;
import Entity.Constants.VehicleType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public class ParkingLot extends BaseEntity{
    private String name;
    private String address;
    private final List<Floor> floors;
    private final List<Gate> gates;
    private final EnumSet<VehicleType> vehicleTypesSupported;
    private final EnumSet<ParkingType> parkingTypesSupported;
    int capacity;
    int occupiedCount;

    public ParkingLot(int id, String createdBy, LocalDateTime createdAt, LocalDateTime updatedAt, List<Floor> floors, List<Gate> gates, EnumSet<VehicleType> vehicleTypesSupported, EnumSet<ParkingType> parkingTypesSupported) {
        super(id, createdBy, createdAt, updatedAt);
        this.floors = new ArrayList<>();
        this.gates = gates;
        this.vehicleTypesSupported = vehicleTypesSupported;
        this.parkingTypesSupported = parkingTypesSupported;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public List<Floor> getFloors() {
        return floors;
    }

    public List<Gate> getGates() {
        return gates;
    }

    public EnumSet<VehicleType> getVehicleTypesSupported() {
        return vehicleTypesSupported;
    }

    public EnumSet<ParkingType> getParkingTypesSupported() {
        return parkingTypesSupported;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupiedCount() {
        return occupiedCount;
    }
}
