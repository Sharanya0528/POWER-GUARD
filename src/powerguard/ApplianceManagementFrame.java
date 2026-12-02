package powerguard;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ApplianceManagementFrame extends JFrame {

    private ArrayList<Appliance> appliances =
            new ArrayList<>();

    private DefaultListModel<Appliance> model =
            new DefaultListModel<>();

    private JList<Appliance> applianceList =
            new JList<>(model);

    private JTextField nameField = new JTextField();

    private JTextField powerField = new JTextField();

    private JTextField hoursField = new JTextField();

    private JComboBox<String> typeBox =
            new JComboBox<>(
                    new String[]{"Fan", "AC", "Television"}
            );

    public ApplianceManagementFrame() {

        setTitle("POWER GUARD - Appliance Management");

        setSize(650, 450);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel =
                new JPanel(new GridLayout(5, 2, 5, 5));

        inputPanel.add(new JLabel("Appliance Type:"));
        inputPanel.add(typeBox);

        inputPanel.add(new JLabel("Appliance Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Power (Watts):"));
        inputPanel.add(powerField);

        inputPanel.add(new JLabel("Hours Per Day:"));
        inputPanel.add(hoursField);

        JButton addButton = new JButton("Add Appliance");

        JButton updateButton = new JButton("Update Appliance");

        JButton deleteButton = new JButton("Delete Appliance");

        inputPanel.add(addButton);
        inputPanel.add(updateButton);

        JPanel bottomPanel = new JPanel();

        bottomPanel.add(deleteButton);

        add(inputPanel, BorderLayout.NORTH);

        add(new JScrollPane(applianceList),
                BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);

        // Load previously saved appliances

        loadAppliances();

        // Add appliance

        addButton.addActionListener(e -> addAppliance());

        // Update appliance

        updateButton.addActionListener(e -> updateAppliance());

        // Delete appliance

        deleteButton.addActionListener(e -> deleteAppliance());

        // Select appliance

        applianceList.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                Appliance selected =
                        applianceList.getSelectedValue();

                if (selected != null) {

                    nameField.setText(selected.getName());

                    powerField.setText(
                            String.valueOf(selected.getPowerWatts())
                    );

                    hoursField.setText(
                            String.valueOf(selected.getHoursPerDay())
                    );

                    typeBox.setSelectedItem(
                            selected.getType().equals("Air Conditioner")
                                    ? "AC"
                                    : selected.getType()
                    );
                }
            }
        });

        setVisible(true);
    }

    // Load appliances from file

    private void loadAppliances() {

        try {

            appliances.addAll(FileManager.loadAppliances());

            refreshList();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load appliance information."
            );
        }
    }

    // Refresh appliance list

    private void refreshList() {

        model.clear();

        for (Appliance appliance : appliances) {

            model.addElement(appliance);
        }
    }

    // Save appliances

    private void saveData() {

        try {

            FileManager.saveAppliances(appliances);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save appliance information."
            );
        }
    }

    // Create appliance

    private Appliance createAppliance(
            String type,
            String name,
            double power,
            double hours) {

        switch (type) {

            case "Fan":
                return new Fan(name, power, hours);

            case "AC":
                return new AC(name, power, hours);

            case "Television":
                return new Television(name, power, hours);

            default:
                throw new IllegalArgumentException(
                        "Invalid appliance type."
                );
        }
    }

    // Validate input

    private void validateInput(
            String name,
            double power,
            double hours) {

        if (name.trim().isEmpty()
                || name.contains("|")
                || power <= 0
                || hours < 0
                || hours > 24) {

            throw new IllegalArgumentException(
                    "Enter a valid name, positive power and 0-24 hours."
            );
        }
    }

    // Add appliance

    private void addAppliance() {

        try {

            String name = nameField.getText();

            double power =
                    Double.parseDouble(powerField.getText());

            double hours =
                    Double.parseDouble(hoursField.getText());

            validateInput(name, power, hours);

            Appliance appliance = createAppliance(
                    (String) typeBox.getSelectedItem(),
                    name,
                    power,
                    hours
            );

            appliances.add(appliance);

            refreshList();

            saveData();

            clearFields();

            JOptionPane.showMessageDialog(
                    this,
                    "Appliance added successfully!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter valid numbers for power and hours."
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    // Update appliance

    private void updateAppliance() {

        int index = applianceList.getSelectedIndex();

        if (index == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an appliance."
            );

            return;
        }

        try {

            String name = nameField.getText();

            double power =
                    Double.parseDouble(powerField.getText());

            double hours =
                    Double.parseDouble(hoursField.getText());

            validateInput(name, power, hours);

            Appliance updated = createAppliance(
                    (String) typeBox.getSelectedItem(),
                    name,
                    power,
                    hours
            );

            appliances.set(index, updated);

            refreshList();

            saveData();

            clearFields();

            JOptionPane.showMessageDialog(
                    this,
                    "Appliance updated successfully!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter valid numbers."
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    // Delete appliance

    private void deleteAppliance() {

        int index = applianceList.getSelectedIndex();

        if (index == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an appliance."
            );

            return;
        }

        appliances.remove(index);

        refreshList();

        saveData();

        clearFields();

        JOptionPane.showMessageDialog(
                this,
                "Appliance deleted successfully!"
        );
    }

    // Clear input fields

    private void clearFields() {

        nameField.setText("");

        powerField.setText("");

        hoursField.setText("");

        typeBox.setSelectedIndex(0);

        applianceList.clearSelection();
    }
}