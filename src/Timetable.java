import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Timetable {
    private List<String> entries = new ArrayList<>();
    private final String FILE_NAME = "timetable.txt";

    public void addEntry(String subject, String date, String time, String notes) {
        String entry = subject + " | " + date + " | " + time + " | " + notes;
        entries.add(entry);
        saveToFile();
    }

    public List<String> getEntries() {
        return entries;
    }

    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String entry : entries) {
                writer.write(entry);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadFromFile() {
        entries.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                entries.add(line);
            }
        } catch (IOException e) {
            // Ignore if file not found
        }
    }
    public void clearAll() {
        entries.clear();
        saveToFile(); // also clears the file
    }

}
