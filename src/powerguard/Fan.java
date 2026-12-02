package powerguard;

public class Fan extends Appliance {

    public Fan(String name, double power, double hours) {
        super(name, power, hours);
    }

    @Override
    public String getType() {
        return "Fan";
    }
}