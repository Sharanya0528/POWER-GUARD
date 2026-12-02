package powerguard;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class ConsumptionEntryFrame extends JFrame {

    private JTextField dateField = new JTextField();

    private JTextField applianceField = new JTextField();

    private JTextField unitsField = new JTextField();

    private JTextField rateField = new JTextField();

    public ConsumptionEntryFrame() {

        setTitle("POWER GUARD - Save Consumption");

        setSize(450, 350);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(6, 2, 10, 10));

        JButton saveButton = new JButton("Save Record");

        dateField.setText(LocalDate.now().toString());

        add(new JLabel("Date (YYYY-MM-DD):"));
        add(dateField);

        add(new JLabel("Appliance Name:"));
        add(applianceField);

        add(new JLabel("Electricity Units (kWh):"));
        add(unitsField);

        add(new JLabel("Rate per Unit (AED):"));
        add(rateField);

        add(new JLabel(""));
        add(saveButton);

        saveButton.addActionListener(e -> saveRecord());

        setVisible(true);
    }

    private void saveRecord() {

        try {

            String date = dateField.getText().trim();

            String appliance = applianceField.getText().trim();

            double units =
                    Double.parseDouble(unitsField.getText());

            double rate =
                    Double.parseDouble(rateField.getText());

            LocalDate.parse(date);

            if (appliance.isEmpty()
                    || appliance.contains("|")
                    || units < 0
                    || rate < 0) {

                throw new IllegalArgumentException(
                        "Enter valid consumption details."
                );
            }

            double bill = units * rate;

            ConsumptionHistory history =
                    new ConsumptionHistory();

            ConsumptionRecord record =
                    new ConsumptionRecord(
                            date,
                            appliance,
                            units,
                            bill
                    );

            history.addRecord(record);

            JOptionPane.showMessageDialog(
                    this,
                    "Consumption Record Saved!\n"
                            + "Units: " + units + " kWh\n"
                            + "Estimated Bill: AED "
                            + String.format("%.2f", bill)
            );

            dateField.setText(LocalDate.now().toString());

            applianceField.setText("");

            unitsField.setText("");

            rateField.setText("");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save record: " + e.getMessage()
            );
        }
    }
}