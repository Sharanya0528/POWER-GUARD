package powerguard;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String FOLDER = "powerguard_data";

    private static final String APPLIANCE_FILE =
            FOLDER + "/appliances.txt";

    private static final String HISTORY_FILE =
            FOLDER + "/history.txt";


    // Save appliance details

    public static void saveAppliances(List<Appliance> appliances)
            throws IOException {

        File folder = new File(FOLDER);
        folder.mkdirs();

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(APPLIANCE_FILE))) {

            for (Appliance a : appliances) {

                writer.println(
                        a.getType() + "|" +
                                a.getName() + "|" +
                                a.getPowerWatts() + "|" +
                                a.getHoursPerDay()
                );
            }
        }
    }


    // Load appliance details

    public static ArrayList<Appliance> loadAppliances()
            throws IOException {

        ArrayList<Appliance> appliances = new ArrayList<>();

        File file = new File(APPLIANCE_FILE);

        if (!file.exists()) {
            return appliances;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length == 4) {

                    String type = data[0];
                    String name = data[1];
                    double power = Double.parseDouble(data[2]);
                    double hours = Double.parseDouble(data[3]);

                    if (type.equals("Fan")) {
                        appliances.add(new Fan(name, power, hours));
                    }

                    else if (type.equals("Air Conditioner")) {
                        appliances.add(new AC(name, power, hours));
                    }

                    else if (type.equals("Television")) {
                        appliances.add(new Television(name, power, hours));
                    }
                }
            }
        }

        return appliances;
    }


    // Save consumption history

    public static void saveHistory(List<ConsumptionRecord> records)
            throws IOException {

        File folder = new File(FOLDER);
        folder.mkdirs();

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(HISTORY_FILE))) {

            for (ConsumptionRecord record : records) {

                writer.println(
                        record.getDate() + "|" +
                                record.getApplianceName() + "|" +
                                record.getUnits() + "|" +
                                record.getBill()
                );
            }
        }
    }


    // Load consumption history

    public static ArrayList<ConsumptionRecord> loadHistory()
            throws IOException {

        ArrayList<ConsumptionRecord> records = new ArrayList<>();

        File file = new File(HISTORY_FILE);

        if (!file.exists()) {
            return records;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length == 4) {

                    records.add(
                            new ConsumptionRecord(
                                    data[0],
                                    data[1],
                                    Double.parseDouble(data[2]),
                                    Double.parseDouble(data[3])
                            )
                    );
                }
            }
        }

        return records;
    }
}