package powerguard;

public class AlertManager {

    public String checkLimit(double units, double limit) {

        if (units < 0 || limit <= 0) {
            throw new IllegalArgumentException("Invalid consumption or limit");
        }

        if (units > limit) {
            return "WARNING! Monthly electricity limit exceeded!";
        } else {
            return "Your electricity usage is within the limit.";
        }
    }
}
