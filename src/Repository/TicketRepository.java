package Repository;

import Entity.Ticket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TicketRepository implements Repository<Ticket>{
    private final HashMap<Integer, Ticket> tickets;
    private static int id = 1;
    public TicketRepository() {
        this.tickets = new HashMap<>();
    }

    @Override
    public Ticket save(Ticket ticket) {
        if(!tickets.containsKey(ticket.getId())){
            ticket.setId(id++);
        }
        tickets.put(ticket.getId(), ticket);
        return ticket;
    }

    @Override
    public Ticket getById(int id) {
        return tickets.get(id);
    }

    @Override
    public List<Ticket> getAll() {
        return new ArrayList<>(tickets.values());
    }
}
