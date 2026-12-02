package powerguard;

public class bill {

    public double calculateBill(double monthlyUnits, double rate) {

        if (monthlyUnits < 0 || rate < 0) {
            throw new IllegalArgumentException("Invalid input");
        }

        return monthlyUnits * rate;
    }
}
