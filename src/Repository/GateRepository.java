package Repository;

import Entity.Gate;
import Exception.GateNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GateRepository implements Repository<Gate>{
    private final Map<Integer, Gate> gateMap;
    private static int id = 1;
    public GateRepository(){
        gateMap = new HashMap<>();
    }

    @Override
    public Gate save(Gate gate){
        if(!gateMap.containsKey(gate.getId())){
            gate.setId(id++);
        }
        gateMap.put(gate.getId(), gate);
        return gate;
    }

    @Override
    public Gate getById(int id){
        if(!gateMap.containsKey(id)){
            throw new GateNotFoundException("Gate with " + id + " not found");
        }
        return gateMap.get(id);
    }

    @Override
    public List<Gate> getAll() {
        return new ArrayList<>(gateMap.values());
    }
}
