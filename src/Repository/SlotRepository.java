package Repository;

import Entity.Slot;
import Exception.SlotNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SlotRepository implements Repository<Slot>{
    private final HashMap<Integer, Slot> slots;
    private static int id = 1;

    public SlotRepository(){
        slots = new HashMap<>();
    }

    @Override
    public Slot save(Slot slot){
        if(!slots.containsKey(slot.getId())){
            slot.setId(id++);
        }
        slots.put(slot.getId(), slot);
        return slot;
    }

    @Override
    public Slot getById(int id){
        if(!slots.containsKey(id)){
            throw new SlotNotFoundException("Slot with " + id + " not found");
        }
        return slots.get(id);
    }

    @Override
    public List<Slot> getAll() {
        return new ArrayList<>(slots.values());
    }
}
