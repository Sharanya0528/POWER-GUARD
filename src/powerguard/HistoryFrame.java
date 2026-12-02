package powerguard;

import javax.swing.*;
import java.awt.*;

public class HistoryFrame extends JFrame {

    public HistoryFrame() {

        setTitle("POWER GUARD - Consumption History");

        setSize(600, 400);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextArea historyArea = new JTextArea();

        historyArea.setEditable(false);

        historyArea.setFont(new Font("Arial", Font.PLAIN, 14));

        ConsumptionHistory history = new ConsumptionHistory();

        if (history.getRecords().isEmpty()) {

            historyArea.setText("No consumption records available.");

        } else {

            for (ConsumptionRecord record : history.getRecords()) {

                historyArea.append(record.toString() + "\n\n");
            }
        }

        JScrollPane scrollPane = new JScrollPane(historyArea);

        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }
}