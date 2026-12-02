package powerguard;

public class ElectricityMonitor implements ElectricityCalculator {

    @Override
    public double calculateUnits(double power, double hours) {

        return (power * hours) / 1000;

    }

    public double calculateMonthlyUnits(double dailyUnits) {

        return dailyUnits * 30;

    }
}