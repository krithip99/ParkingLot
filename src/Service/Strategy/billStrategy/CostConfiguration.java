package Service.Strategy.billStrategy;

import Entity.Constants.ParkingType;
import Entity.Constants.VehicleType;

import java.util.HashMap;

public class CostConfiguration {
    public static final HashMap<VehicleType, Integer> initialHourCost;
    public static final HashMap<VehicleType, Integer> additionalHourCost;

    public static final HashMap<ParkingType, Integer> parkingTypeCost;
    public static final int SURGE_MULTIPLIER = 2;

    static{
        initialHourCost = new HashMap<>();
        additionalHourCost = new HashMap<>();
        parkingTypeCost = new HashMap<>();

        initialHourCost.put(VehicleType.TWO_WHEELER, 10);
        initialHourCost.put(VehicleType.FOUR_WHEELER, 20);

        additionalHourCost.put(VehicleType.TWO_WHEELER, 5);
        additionalHourCost.put(VehicleType.FOUR_WHEELER, 10);
        parkingTypeCost.put(ParkingType.NORMAL_PARKING, 2);
        parkingTypeCost.put(ParkingType.LUXURY_PARKING, 100);
        parkingTypeCost.put(ParkingType.EV_PARKING, 50);
        parkingTypeCost.put(ParkingType.LONG_TERM_PARKING, 75);
    }
}
