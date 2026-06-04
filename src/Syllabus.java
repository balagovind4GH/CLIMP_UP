import java.io.*;
import java.util.*;

public class Syllabus {
    // Each subject → list of topics
    private Map<String, List<Topic>> subjects = new HashMap<>();

    // Inner class for Topic
    public static class Topic implements Serializable {
    	private static final long serialVersionUID = 1L;

        private String name;
        private boolean completed;

        public Topic(String name) {
            this.name = name;
            this.completed = false;
            

        }

        public String getName() { return name; }
        public boolean isCompleted() { return completed; }
        public void setCompleted(boolean completed) { this.completed = completed; }
    }

    // Add subject
    public void addSubject(String subject) {
        subjects.putIfAbsent(subject, new ArrayList<>());
        saveToFile();
    }

    // Add topic
    public void addTopic(String subject, String topic) {
        subjects.putIfAbsent(subject, new ArrayList<>());
        subjects.get(subject).add(new Topic(topic));
        saveToFile();
    }

    // Remove subject
    public void removeSubject(String subject) {
        subjects.remove(subject);
        saveToFile();
    }

    // Remove topic
    public void removeTopic(String subject, String topic) {
        if (subjects.containsKey(subject)) {
            subjects.get(subject).removeIf(t -> t.getName().equals(topic));
            saveToFile();
        }
    }

    // Mark completed/uncompleted
    public void markCompleted(String subject, String topic, boolean completed) {
        if (subjects.containsKey(subject)) {
            for (Topic t : subjects.get(subject)) {
                if (t.getName().equals(topic)) {
                    t.setCompleted(completed);
                    break;
                }
            }
            saveToFile();
        }
    }

    // Get subjects
    public Set<String> getSubjects() {
        return subjects.keySet();
    }

    // Get topics
    public List<Topic> getTopics(String subject) {
        return subjects.getOrDefault(subject, new ArrayList<>());
    }

    // ===== File Persistence =====
    private static final String FILE_NAME = "syllabus.dat";

    public void saveToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(subjects);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            subjects = (Map<String, List<Topic>>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            subjects = new HashMap<>(); // start fresh if no file
        }
    }
}
