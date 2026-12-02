package powerguard;

public class AC extends Appliance {

    public AC(String name, double power, double hours) {
        super(name, power, hours);
    }

    @Override
    public String getType() {
        return "Air Conditioner";
    }
}