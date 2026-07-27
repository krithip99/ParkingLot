package Service.Strategy.billStrategy;

import Entity.Ticket;

public class NormalBillingStrategy implements BillGenerationStrategy{
    @Override
    public double generateBill(Ticket ticket, int occupancyRatio) {
        return BillingStrategyHelper.getBaseBillAmount(ticket);
    }
}
