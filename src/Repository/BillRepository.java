package Repository;

import Entity.Bill;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import Exception.BillNotFoundException;
public class BillRepository implements Repository<Bill>{
    private final HashMap<Integer, Bill> bills;
    private static int id = 1;

    public BillRepository() {
        this.bills = new HashMap<>();
    }

    @Override
    public Bill save(Bill bill) {
        if(!bills.containsKey(bill.getId())){
            bill.setId(id++);
        }
        bills.put(bill.getId(), bill);
        return bill;
    }

    @Override
    public Bill getById(int id) {
        if(!bills.containsKey(id)){
            throw new BillNotFoundException("Bill with " + id + " not found");
        }
        return bills.get(id);
    }

    @Override
    public List<Bill> getAll() {
        return new ArrayList<>(bills.values());
    }
}
