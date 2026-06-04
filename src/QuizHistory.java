import java.io.*;
import java.util.*;

public class QuizHistory implements Serializable {
    private static final long serialVersionUID = 1L;

    // For average results (your original design)
    private Map<String, Double> results = new HashMap<>();

    // For detailed per-quiz tracking
    public static class Record implements Serializable {
    	private static final long serialVersionUID = 1L;
        public String subject;
        public int correct;
        public int total;

        public Record(String subject, int correct, int total) {
            this.subject = subject;
            this.correct = correct;
            this.total = total;
        }
        public int getCorrect() { return correct; }
        public int getTotal() { return total; }
        public String getSubject() { return subject; }

    }

    private List<Record> records = new ArrayList<>();

    // === New methods expected by App.java ===
    public void addRecord(String subject, int correct, int total) {
        records.add(new Record(subject, correct, total));
        saveToFile();
    }

    public List<Record> getRecords() {
        return records;
    }

    public void clearAll() {
        records.clear();
        results.clear();
        saveToFile();
    }

    // === Your original methods (keep these) ===
    public void addResult(String subject, double score) {
        results.put(subject, score);
        saveToFile();
    }

    public Map<String, Double> getResults() {
        return results;
    }

    // === Persistence ===
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("quizHistory.dat"))) {
            oos.writeObject(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static QuizHistory loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("quizHistory.dat"))) {
            return (QuizHistory) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new QuizHistory();
        }
    }
}
