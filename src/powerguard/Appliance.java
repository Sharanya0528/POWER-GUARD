package powerguard;

public abstract class Appliance {

    private String name;
    private double powerWatts;
    private double hoursPerDay;

    public Appliance(String name, double powerWatts, double hoursPerDay) {
        this.name = name;
        this.powerWatts = powerWatts;
        this.hoursPerDay = hoursPerDay;
    }

    public String getName() {
        return name;
    }

    public double getPowerWatts() {
        return powerWatts;
    }

    public double getHoursPerDay() {
        return hoursPerDay;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPowerWatts(double powerWatts) {
        this.powerWatts = powerWatts;
    }

    public void setHoursPerDay(double hoursPerDay) {
        this.hoursPerDay = hoursPerDay;
    }

    public abstract String getType();

    public String toString() {
        return getType() + " - " + name;
    }
}