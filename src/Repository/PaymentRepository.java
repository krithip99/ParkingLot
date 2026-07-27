package Repository;

import Entity.Payment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PaymentRepository implements Repository<Payment> {
    private final HashMap<Integer, Payment> payments;
    private static int id = 1;
    public PaymentRepository() {
        this.payments = new HashMap<>();
    }

    @Override
    public Payment save(Payment payment) {
        if(!payments.containsKey(payment.getId())){
            payment.setId(id++);
        }
        payments.put(payment.getId(), payment);
        return payment;
    }

    @Override
    public Payment getById(int id) {
        return payments.get(id);
    }

    @Override
    public List<Payment> getAll() {
        return new ArrayList<>(payments.values());
    }
}
