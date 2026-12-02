package powerguard;

import javax.swing.*;
import java.awt.*;

public class CalculatorFrame extends JFrame {

    public CalculatorFrame() {

        setTitle("POWER GUARD - Electricity Monitor");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        JTextField power = new JTextField();
        JTextField hours = new JTextField();
        JTextField rate = new JTextField();
        JTextField limit = new JTextField();

        JButton calculate = new JButton("Calculate");

        JLabel result = new JLabel("Enter appliance details");

        add(new JLabel("Power (Watts):"));
        add(power);

        add(new JLabel("Hours per day:"));
        add(hours);

        add(new JLabel("Rate per unit (AED):"));
        add(rate);

        add(new JLabel("Monthly limit (units):"));
        add(limit);

        add(calculate);
        add(result);

        calculate.addActionListener(e -> {

            try {
                double p = Double.parseDouble(power.getText());
                double h = Double.parseDouble(hours.getText());
                double r = Double.parseDouble(rate.getText());
                double l = Double.parseDouble(limit.getText());

                if (p <= 0 || h < 0 || h > 24 || r < 0 || l <= 0) {
                    throw new IllegalArgumentException("Enter valid values.");
                }

                ElectricityMonitor monitor = new ElectricityMonitor();
                bill bill = new bill();
                AlertManager alert = new AlertManager();

                double daily = monitor.calculateUnits(p, h);
                double monthly = monitor.calculateMonthlyUnits(daily);
                double totalBill = bill.calculateBill(monthly, r);

                String message = alert.checkLimit(monthly, l);

                result.setText("<html>Daily: " + daily
                        + " kWh<br>Monthly: " + monthly
                        + " kWh<br>Bill: AED " + totalBill
                        + "<br>" + message + "</html>");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter numbers only.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        setVisible(true);
    }
}