package Repository;

import Entity.ParkingLot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ParkingLotRepository implements Repository<ParkingLot> {
    private final HashMap<Integer, ParkingLot> parkingLots;
    private static int id = 1;
    public ParkingLotRepository() {
        this.parkingLots = new HashMap<>();
    }

    @Override
    public ParkingLot save(ParkingLot parkingLot) {
        if(!parkingLots.containsKey(parkingLot.getId())){
            parkingLot.setId(id++);
        }
        parkingLots.put(id, parkingLot);
        return parkingLot;
    }

    @Override
    public ParkingLot getById(int id) {
        return parkingLots.get(id);
    }

    @Override
    public List<ParkingLot> getAll() {
        return new ArrayList<>(parkingLots.values());
    }
}
