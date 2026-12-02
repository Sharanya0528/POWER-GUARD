package powerguard;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame(User user) {

        setTitle("POWER GUARD - Dashboard");
        setSize(550, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel(
                "POWER GUARD DASHBOARD",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel welcome = new JLabel(
                "Welcome, " + user.getUsername(),
                SwingConstants.CENTER
        );

        welcome.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel topPanel = new JPanel(new GridLayout(2, 1));

        topPanel.add(title);
        topPanel.add(welcome);

        JPanel buttonPanel = new JPanel(
                new GridLayout(5, 1, 10, 10)
        );

        JButton applianceButton =
                new JButton("Manage Appliances");

        JButton calculatorButton =
                new JButton("Electricity Calculator");

        JButton entryButton =
                new JButton("Save Consumption Record");

        JButton historyButton =
                new JButton("Consumption History");

        JButton reportButton =
                new JButton("Monthly Report");

        buttonPanel.add(applianceButton);
        buttonPanel.add(calculatorButton);
        buttonPanel.add(entryButton);
        buttonPanel.add(historyButton);
        buttonPanel.add(reportButton);

        JButton logoutButton = new JButton("Logout");

        add(topPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(logoutButton, BorderLayout.SOUTH);

        applianceButton.addActionListener(e ->
                new ApplianceManagementFrame()
        );

        calculatorButton.addActionListener(e ->
                new CalculatorFrame()
        );

        entryButton.addActionListener(e ->
                new ConsumptionEntryFrame()
        );

        historyButton.addActionListener(e ->
                new HistoryFrame()
        );

        reportButton.addActionListener(e ->
                new ReportFrame()
        );

        logoutButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        setVisible(true);
    }
}