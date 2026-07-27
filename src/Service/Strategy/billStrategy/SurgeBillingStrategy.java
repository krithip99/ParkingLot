package Service.Strategy.billStrategy;

import Entity.Ticket;

public class SurgeBillingStrategy implements BillGenerationStrategy{
    @Override
    public double generateBill(Ticket ticket, int occupancyRatio) {
        double billBaseCost = BillingStrategyHelper.getBaseBillAmount(ticket);
        double surgeCost = 0.0;
        if(occupancyRatio > 0.5 && occupancyRatio <= 0.75){
            surgeCost = billBaseCost * CostConfiguration.SURGE_MULTIPLIER;
        }else if(occupancyRatio > 0.75 && occupancyRatio <= 0.90){
            surgeCost = billBaseCost * CostConfiguration.SURGE_MULTIPLIER * 0.5;
        }else if(occupancyRatio > 0.90){
            surgeCost = billBaseCost * CostConfiguration.SURGE_MULTIPLIER * 2;
        }
        return surgeCost;
    }
}
