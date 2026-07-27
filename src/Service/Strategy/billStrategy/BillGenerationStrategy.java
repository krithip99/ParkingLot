package Service.Strategy.billStrategy;

import Entity.Bill;
import Entity.ParkingLot;
import Entity.Ticket;

public interface BillGenerationStrategy {
    double generateBill(Ticket ticket, int occupancyRatio);
}
