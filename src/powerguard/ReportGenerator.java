package powerguard;

import java.util.ArrayList;

public class ReportGenerator {

    public static String generateMonthlyReport(
            ArrayList<ConsumptionRecord> records,
            String month) {

        double totalUnits = 0;
        double totalBill = 0;

        int count = 0;

        for (ConsumptionRecord record : records) {

            if (record.getDate().startsWith(month)) {

                totalUnits += record.getUnits();

                totalBill += record.getBill();

                count++;
            }
        }

        String report = "POWER GUARD - MONTHLY REPORT\n\n";

        report += "Month: " + month + "\n";

        report += "Number of Records: " + count + "\n";

        report += "Total Electricity Units: "
                + String.format("%.2f", totalUnits)
                + " kWh\n";

        report += "Estimated Total Bill: AED "
                + String.format("%.2f", totalBill)
                + "\n";

        return report;
    }
}