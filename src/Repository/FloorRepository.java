package Repository;

import Entity.Floor;
import Exception.FloorNotFoundException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class FloorRepository implements Repository<Floor>{
    private final HashMap<Integer, Floor> floors;
    private static int id = 1;
    public FloorRepository(){
        floors = new HashMap<>();
    }

    @Override
    public Floor save(Floor floor) {
        if(!floors.containsKey(floor.getId())){
            floor.setId(id++);
        }
        floors.put(floor.getId(), floor);
        return floor;
    }

    @Override
    public Floor getById(int id) {
        if(!floors.containsKey(id)){
            throw new FloorNotFoundException("Floor " + id + " not found");
        }
        return floors.get(id);
    }

    @Override
    public List<Floor> getAll() {
        return new ArrayList<>(floors.values());
    }
}
