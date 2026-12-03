
package ecowatt;

public class EnergyCalculator {

    // Assumed appliance wattages
    public static final double LIGHT_WATTAGE = 20.0;
    public static final double FAN_WATTAGE = 60.0;

    // Assumed electricity tariff per unit
    public static final double COST_PER_UNIT = 8.0;

    // Days considered for monthly estimation
    public static final int DAYS_PER_MONTH = 30;

    // Calculate total energy consumption in kWh
    public static double calculateEnergy(
            int lights, int fans, double hours) {

        double totalWatts =
                (lights * LIGHT_WATTAGE) +
                (fans * FAN_WATTAGE);

        return (totalWatts * hours) / 1000.0;
    }

    // Calculate estimated daily electricity bill
    public static double calculateDailyBill(double energy) {

        return energy * COST_PER_UNIT;
    }

    // Calculate estimated monthly electricity bill
    public static double calculateMonthlyBill(double dailyEnergy) {

        return dailyEnergy * COST_PER_UNIT * DAYS_PER_MONTH;
    }

    // Calculate money wasted in one day
    public static double calculateDailyWasteCost(double wastedEnergy) {

        return wastedEnergy * COST_PER_UNIT;
    }

    // Calculate potential monthly savings
    public static double calculateMonthlySavings(double wastedEnergy) {

        return wastedEnergy * COST_PER_UNIT * DAYS_PER_MONTH;
    }
}
