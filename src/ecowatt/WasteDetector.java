
package ecowatt;

public class WasteDetector {

    public static final double GRACE_PERIOD_HOURS = 1.0;

    public static double calculateWastedEnergy(
            int lights,
            int fans,
            double applianceOnHours,
            double occupiedHours) {

        double extraHours =
                applianceOnHours - occupiedHours;

        double wastedHours =
                extraHours - GRACE_PERIOD_HOURS;

        if (wastedHours <= 0) {
            return 0.0;
        }

        double totalWatts =
                (lights * EnergyCalculator.LIGHT_WATTAGE)
                + (fans * EnergyCalculator.FAN_WATTAGE);

        return (totalWatts * wastedHours) / 1000.0;
    }

    public static boolean detectWaste(
            double applianceOnHours,
            double occupiedHours) {

        return (applianceOnHours - occupiedHours)
                > GRACE_PERIOD_HOURS;
    }
}
