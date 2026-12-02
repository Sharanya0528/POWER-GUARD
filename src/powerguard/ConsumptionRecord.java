package powerguard;

public class ConsumptionRecord {

    private String date;
    private String applianceName;
    private double units;
    private double bill;

    public ConsumptionRecord(String date, String applianceName,
                             double units, double bill) {

        this.date = date;
        this.applianceName = applianceName;
        this.units = units;
        this.bill = bill;
    }

    public String getDate() {
        return date;
    }

    public String getApplianceName() {
        return applianceName;
    }

    public double getUnits() {
        return units;
    }

    public double getBill() {
        return bill;
    }

    @Override
    public String toString() {
        return date + " | " + applianceName +
                " | " + units + " kWh | AED " + bill;
    }
}