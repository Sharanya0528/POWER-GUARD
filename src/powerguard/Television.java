package powerguard;

public class Television extends Appliance {

    public Television(String name, double power, double hours) {
        super(name, power, hours);
    }

    @Override
    public String getType() {
        return "Television";
    }
}