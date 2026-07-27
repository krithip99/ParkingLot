package Service.Strategy.billStrategy;

import Entity.Constants.VehicleType;
import Entity.Slot;
import Entity.Ticket;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class BillingStrategyHelper {
    public static double getBaseBillAmount(Ticket ticket){
        VehicleType vehicleType = ticket.getVehicle().getVehicleType();
        Slot slot = ticket.getSlot();
        LocalDateTime entryTime = ticket.getEntryTime();
        LocalDateTime exitTime = LocalDateTime.now();

        long seconds = ChronoUnit.SECONDS.between(entryTime, exitTime);
        int hours = (int) seconds / 3600;
        int initialCost = CostConfiguration.initialHourCost.get(vehicleType);
        int additionalCost = CostConfiguration.additionalHourCost.get(vehicleType) * (hours-1);
        int parkingTypeCost = CostConfiguration.parkingTypeCost.get(slot.getParkingType());
        return initialCost + additionalCost + parkingTypeCost;
    }
}
