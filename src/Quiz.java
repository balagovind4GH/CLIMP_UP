import java.io.*;
import java.util.*;

public class Quiz implements Serializable {
    private static final long serialVersionUID = 1L;
    private Map<String, List<Question>> subjectQuestions;

    public Quiz() {
        subjectQuestions = new HashMap<>();
    }

    // === Add question ===
    public void addQuestion(String subject, Question q) {
        if (subject == null || subject.trim().isEmpty()) return;
        subject = subject.trim();
        subjectQuestions.computeIfAbsent(subject, k -> new ArrayList<>()).add(q);
        saveToFile();
    }

    public void removeQuestion(String subject, int index) {
        List<Question> questions = subjectQuestions.get(subject);
        if (questions != null && index >= 0 && index < questions.size()) {
            questions.remove(index);
            saveToFile();
        }
    }

    public Set<String> getSubjects() {
        return subjectQuestions.keySet();
    }

    public List<Question> getQuestions(String subject) {
        List<Question> questions = new ArrayList<>(subjectQuestions.getOrDefault(subject, new ArrayList<>()));
        Collections.shuffle(questions);
        return questions;
    }

    // === Save/Load ===
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("quiz.dat"))) {
            oos.writeObject(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Quiz loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("quiz.dat"))) {
            return (Quiz) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new Quiz();
        }
    }

    public void cleanupEmptySubjects() {
        subjectQuestions.remove("");
        subjectQuestions.remove(null);
        Map<String, List<Question>> cleaned = new HashMap<>();

        for (Map.Entry<String, List<Question>> entry : subjectQuestions.entrySet()) {
            String key = entry.getKey();
            if (key == null || key.trim().isEmpty()) continue;
            String normalized = key.trim().toLowerCase();
            cleaned.putIfAbsent(normalized, new ArrayList<>());
            cleaned.get(normalized).addAll(entry.getValue());
        }

        Map<String, List<Question>> fixed = new HashMap<>();
        for (Map.Entry<String, List<Question>> entry : cleaned.entrySet()) {
            String subjectName = entry.getKey().substring(0, 1).toUpperCase() + entry.getKey().substring(1);
            fixed.put(subjectName, entry.getValue());
        }
        subjectQuestions = fixed;
        saveToFile();
    }

    // ✅ Clean Question class
    public static class Question implements Serializable {
    	private static final long serialVersionUID = 1L;
        private String questionText;
        private List<String> options;
        private Set<Integer> correctIndexes;
        private boolean multipleChoice;

        // Constructor
        public Question(String questionText, List<String> options, Set<Integer> correctIndexes, boolean multipleChoice) {
            this.questionText = questionText;
            this.options = options;
            this.correctIndexes = correctIndexes;
            this.multipleChoice = multipleChoice;
        }

        public String getQuestionText() {
            return questionText;
        }

        public List<String> getOptions() {
            return options;
        }

        public Set<Integer> getCorrectIndexes() {
            return correctIndexes;
        }

        public boolean isMultipleChoice() {
            return multipleChoice;
        }
    }}
