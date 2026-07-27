package Entity;

import Entity.Constants.EngineType;
import Entity.Constants.VehicleType;

import java.time.LocalDateTime;

public class Vehicle extends BaseEntity{
    private final String vehicleNumber;
    private VehicleType vehicleType;
    private EngineType engineType;

    public Vehicle(int id, String createdBy, LocalDateTime createdAt, LocalDateTime updatedAt, String vehicleNumber) {
        super(id, createdBy, createdAt, updatedAt);
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public EngineType getEngineType() {
        return engineType;
    }
}
