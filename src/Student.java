import java.io.*;   // ✅ Add this import at the very top
import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private String studentClass;
    private int age;
    private String school;

    // Constructor
    public Student(String name, String studentClass, int age, String school) {
        this.name = name;
        this.studentClass = studentClass;
        this.age = age;
        this.school = school;
    }

    // Empty constructor (default)
    public Student() {}

    // Getters & Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getStudentClass() { return studentClass; }
    public void setStudentClass(String studentClass) { this.studentClass = studentClass; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getSchool() { return school; }
    public void setSchool(String school) { this.school = school; }

    // =============================
    // 🔹 FILE SAVE & LOAD METHODS
    // =============================

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("profile.txt"))) {
            writer.println(name);
            writer.println(studentClass);
            writer.println(age);
            writer.println(school);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("profile.txt"))) {
            this.name = reader.readLine();
            this.studentClass = reader.readLine();
            this.age = Integer.parseInt(reader.readLine());
            this.school = reader.readLine();
        } catch (IOException | NumberFormatException e) {
            // If no file or invalid content, ignore and keep defaults
        }
    }
    public void saveToFile(String profileName) {
    File dir = new File("profiles");
    if (!dir.exists()) {
        dir.mkdir();
    }

    try (PrintWriter writer =
                 new PrintWriter(new FileWriter("profiles/" + profileName + ".txt"))) {

        writer.println(name);
        writer.println(studentClass);
        writer.println(age);
        writer.println(school);

    } catch (IOException e) {
        e.printStackTrace();
    }
}

public void loadFromFile(String profileName) {
    try (BufferedReader reader =
                 new BufferedReader(new FileReader("profiles/" + profileName + ".txt"))) {

        this.name = reader.readLine();
        this.studentClass = reader.readLine();
        this.age = Integer.parseInt(reader.readLine());
        this.school = reader.readLine();

    } catch (IOException | NumberFormatException e) {
        e.printStackTrace();
    }
}

public static List<String> getSavedProfiles() {
    List<String> profiles = new ArrayList<>();

    File dir = new File("profiles");

    if (!dir.exists()) {
        dir.mkdir();
    }

    File[] files = dir.listFiles();

    if (files != null) {
        for (File file : files) {
            String name = file.getName();

            if (name.endsWith(".txt")) {
                profiles.add(name.replace(".txt", ""));
            }
        }
    }

    return profiles;
}
}
