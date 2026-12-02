package powerguard;

import javax.swing.*;
import java.awt.*;

public class ReportFrame extends JFrame {

    public ReportFrame() {

        setTitle("POWER GUARD - Monthly Report");

        setSize(500, 400);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();

        JLabel monthLabel = new JLabel("Enter Month (YYYY-MM):");

        JTextField monthField = new JTextField(10);

        JButton generateButton = new JButton("Generate Report");

        topPanel.add(monthLabel);

        topPanel.add(monthField);

        topPanel.add(generateButton);

        JTextArea reportArea = new JTextArea();

        reportArea.setEditable(false);

        reportArea.setFont(new Font("Arial", Font.PLAIN, 14));

        generateButton.addActionListener(e -> {

            String month = monthField.getText().trim();

            if (!month.matches("\\d{4}-\\d{2}")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter the month in YYYY-MM format."
                );

                return;
            }

            ConsumptionHistory history = new ConsumptionHistory();

            String report = ReportGenerator.generateMonthlyReport(
                    history.getRecords(),
                    month
            );

            reportArea.setText(report);
        });

        add(topPanel, BorderLayout.NORTH);

        add(new JScrollPane(reportArea), BorderLayout.CENTER);

        setVisible(true);
    }
}