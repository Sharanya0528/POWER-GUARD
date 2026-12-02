package powerguard;

import java.io.IOException;
import java.util.ArrayList;

public class ConsumptionHistory {

    private ArrayList<ConsumptionRecord> records;

    public ConsumptionHistory() {

        try {
            records = FileManager.loadHistory();
        } catch (IOException e) {
            records = new ArrayList<>();
            System.out.println("Unable to load history.");
        }
    }


    // Add a new consumption record

    public void addRecord(ConsumptionRecord record)
            throws IOException {

        records.add(record);

        FileManager.saveHistory(records);
    }


    // Get all records

    public ArrayList<ConsumptionRecord> getRecords() {

        return records;
    }


    // Save all records

    public void saveRecords() throws IOException {

        FileManager.saveHistory(records);
    }
}