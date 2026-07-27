package Repository;

import Entity.Vehicle;

import javax.management.openmbean.TabularData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class VehicleRepository implements Repository<Vehicle>{
    private final HashMap<Integer, Vehicle> vehicles;
    public static int id = 1;
    public VehicleRepository() {
        this.vehicles = new HashMap<>();
    }

    @Override
    public Vehicle save(Vehicle vehicle) {
        if(!vehicles.containsKey(vehicle.getId())){
            vehicle.setId(id++);
        }
        vehicles.put(vehicle.getId(), vehicle);
        return vehicle;
    }

    @Override
    public Vehicle getById(int id) {
        return vehicles.get(id);
    }

    @Override
    public List<Vehicle> getAll() {
        return new ArrayList<>(vehicles.values());
    }
}
