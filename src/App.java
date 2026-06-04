// App.java
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.chart.*;
import java.time.LocalDate;
import java.util.*;
import javafx.scene.paint.Color;


//REMOVE these
//import de.jensd.fx.glyphs.fontawesome.FontAwesomeIconView;
//import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

//ADD these instead
import org.kordamp.ikonli.javafx.FontIcon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;





public class App extends Application {

    // Models (from your project files)
    private Student student;
    private Timetable timetable;
    private Syllabus syllabus;
    private Quiz quiz;
    private QuizHistory quizHistory;

    // UI root & state
    private BorderPane root;
    private ListView<String> progressListView = new ListView<>();

    @Override
    
    
    public void start(Stage primaryStage) {
        student = new Student();
        student.loadFromFile();

        timetable = new Timetable();
        timetable.loadFromFile();

        syllabus = new Syllabus();
        syllabus.loadFromFile();

        quiz = Quiz.loadFromFile();
        quiz.cleanupEmptySubjects();                                                                                                                                                                                                                                                                                             

        quizHistory = QuizHistory.loadFromFile();

        // root layout
        root = new BorderPane();
        root.setPadding(new Insets(8));
        root.setStyle("-fx-background-color:#0d1117;");

        // sidebar
        VBox sidebar = new VBox(8);
        sidebar.setPadding(new Insets(10));
        sidebar.setPrefWidth(200);
        sidebar.setStyle("-fx-background-color:#161b22; -fx-border-width:0 1 0 0; -fx-border-color:#30363d;");

        // buttons with icons (using Ikonli)
        Button btnProfile = createSidebarButton("Profile", FontAwesomeSolid.USER);
        Button btnTimetable = createSidebarButton("Timetable", FontAwesomeSolid.CALENDAR);
        Button btnSyllabus = createSidebarButton("Syllabus", FontAwesomeSolid.BOOK);
        Button btnQuiz = createSidebarButton("Quiz", FontAwesomeSolid.QUESTION);
        Button btnProgress = createSidebarButton("Progress", FontAwesomeSolid.CHART_LINE);
        Button btnImprovements = createSidebarButton("Improvements", FontAwesomeSolid.LIGHTBULB);

        // actions
        btnProfile.setOnAction(e -> showProfile());
        btnTimetable.setOnAction(e -> showTimetable());
        btnSyllabus.setOnAction(e -> showSyllabus());
        btnQuiz.setOnAction(e -> showQuiz());
        btnProgress.setOnAction(e -> showProgress());
        btnImprovements.setOnAction(e -> showImprovements());

        sidebar.getChildren().addAll(btnProfile, btnTimetable, btnSyllabus, btnQuiz, btnProgress, btnImprovements);
        root.setLeft(sidebar);

        // main content
        showProfile();

        // ✅ create Scene before styling
        Scene scene = new Scene(root, 1000, 700);
        scene.getStylesheets().add(getClass().getResource("dark-theme.css").toExternalForm());
        primaryStage.setScene(scene);

        primaryStage.setTitle("CLIMP_UP");
        primaryStage.show();
    }

    private Button createSidebarButton(String text, FontAwesomeSolid iconType) {
        FontIcon icon = new FontIcon(iconType);
        icon.setIconSize(18);
        icon.setIconColor(Color.CYAN);

        Button btn = new Button(text, icon);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setContentDisplay(ContentDisplay.LEFT);
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 13px;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #00c6ff; -fx-text-fill: black; -fx-font-size: 13px;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 13px;"));
        return btn;
    }





    // ---------------- Profile ----------------
   private void showProfile() {

    VBox page = new VBox(10);
    page.setPadding(new Insets(20));

    Label title = new Label("👤 Student Profile");
    title.setStyle("-fx-font-size:16px; -fx-font-weight:bold;");

    ComboBox<String> profileBox = new ComboBox<>();
    profileBox.getItems().addAll(Student.getSavedProfiles());

    Button loadBtn = new Button("Load Profile");

    TextField nameField = new TextField(nonNull(student.getName()));
    TextField classField = new TextField(nonNull(student.getStudentClass()));
    TextField ageField = new TextField(
            student.getAge() == 0 ? "" : String.valueOf(student.getAge()));
    TextField schoolField = new TextField(nonNull(student.getSchool()));

    TextField newProfileField = new TextField();
    newProfileField.setPromptText("Profile Name");

    Button saveCurrentBtn = new Button("Save Current");
    Button saveAsBtn = new Button("Save As New");

    Label status = new Label();

    loadBtn.setOnAction(e -> {

        String selected = profileBox.getValue();

        if (selected == null) {
            status.setText("Select a profile.");
            return;
        }

        student.loadFromFile(selected);

        nameField.setText(nonNull(student.getName()));
        classField.setText(nonNull(student.getStudentClass()));
        ageField.setText(
                student.getAge() == 0 ? "" : String.valueOf(student.getAge()));
        schoolField.setText(nonNull(student.getSchool()));

        status.setText("✅ Profile loaded.");
    });

    saveCurrentBtn.setOnAction(e -> {

        student.setName(nameField.getText().trim());
        student.setStudentClass(classField.getText().trim());

        try {
            student.setAge(Integer.parseInt(ageField.getText().trim()));
        } catch (NumberFormatException ex) {
            student.setAge(0);
        }

        student.setSchool(schoolField.getText().trim());

        String selected = profileBox.getValue();

        if (selected == null) {
            status.setText("Select a profile first.");
            return;
        }

        student.saveToFile(selected);

        status.setText("✅ Profile updated.");
    });

    saveAsBtn.setOnAction(e -> {

        String profileName = newProfileField.getText().trim();

        if (profileName.isEmpty()) {
            status.setText("Enter profile name.");
            return;
        }

        student.setName(nameField.getText().trim());
        student.setStudentClass(classField.getText().trim());

        try {
            student.setAge(Integer.parseInt(ageField.getText().trim()));
        } catch (NumberFormatException ex) {
            student.setAge(0);
        }

        student.setSchool(schoolField.getText().trim());

        student.saveToFile(profileName);

        if (!profileBox.getItems().contains(profileName)) {
            profileBox.getItems().add(profileName);
        }

        profileBox.setValue(profileName);

        status.setText("✅ New profile saved.");
    });

    page.getChildren().addAll(
            title,

            new Label("Saved Profiles"),
            new HBox(10, profileBox, loadBtn),

            new Label("Name:"), nameField,
            new Label("Class:"), classField,
            new Label("Age:"), ageField,
            new Label("School:"), schoolField,

            new Label("New Profile Name:"),
            newProfileField,

            new HBox(10, saveCurrentBtn, saveAsBtn),

            status
    );

    root.setCenter(page);
}private String nonNull(String s) {
    return s == null ? "" : s;
}
    // ---------------- Timetable ----------------
    private void showTimetable() {
        VBox page = new VBox(10);
        page.setPadding(new Insets(20));

        Label title = new Label("📅 Timetable / Study Planner");
        title.setStyle("-fx-font-size:16px; -fx-font-weight:bold;");

        TextField subjectField = new TextField();
        subjectField.setPromptText("Subject");

        TextField timeField = new TextField();
        timeField.setPromptText("Time (e.g. 17:00)");

        TextField notesField = new TextField();
        notesField.setPromptText("Notes (optional)");

        Button addBtn = new Button("Add Plan");
        Button clearBtn = new Button("Clear All");

        ListView<String> historyView = new ListView<>();
        historyView.getItems().addAll(timetable.getEntries());

        addBtn.setOnAction(e -> {
            String s = subjectField.getText().trim();
            String t = timeField.getText().trim();
            String notes = notesField.getText().trim();
            String date = LocalDate.now().toString();
            if (s.isEmpty() || t.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Please enter subject and time.");
                return;
            }
            timetable.addEntry(s, date, t, notes);
            historyView.getItems().add(s + " | " + date + " | " + t + " | " + notes);
            subjectField.clear(); timeField.clear(); notesField.clear();
        });

        clearBtn.setOnAction(e -> {
            timetable.clearAll();
            historyView.getItems().clear();
        });

        page.getChildren().addAll(title, subjectField, timeField, notesField, new HBox(8, addBtn, clearBtn),
                new Label("Study History:"), historyView);

        root.setCenter(page);
    }

    // ---------------- Syllabus ----------------
    private void showSyllabus() {
        BorderPane page = new BorderPane();
        page.setPadding(new Insets(16));

        VBox top = new VBox(8);
        Label title = new Label("📖 Syllabus Manager");
        title.setStyle("-fx-font-size:16px; -fx-font-weight:bold;");

        TextField newSubjectField = new TextField();
        newSubjectField.setPromptText("New subject name");
        Button addSubjectBtn = new Button("Add Subject");
        HBox addRow = new HBox(8, newSubjectField, addSubjectBtn);

        top.getChildren().addAll(title, addRow);

        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Runnable refreshTabs = () -> {};
 {
            tabPane.getTabs().clear();
            List<String> subjects = new ArrayList<>(syllabus.getSubjects());
            Collections.sort(subjects);
            for (String subj : subjects) {
                Tab t = new Tab(subj);
                VBox content = new VBox(8);
                content.setPadding(new Insets(8));

                // Topics
                for (Syllabus.Topic tp : syllabus.getTopics(subj)) {
                    CheckBox cb = new CheckBox(tp.getName());
                    cb.setSelected(tp.isCompleted());
                    cb.setOnAction(ev -> syllabus.markCompleted(subj, tp.getName(), cb.isSelected()));
                    content.getChildren().add(cb);
                }

                // add topic controls
                TextField topicField = new TextField();
                topicField.setPromptText("New topic name");
                Button addTopicBtn = new Button("Add Topic");
                addTopicBtn.setOnAction(ev -> {
                    String tok = topicField.getText().trim();
                    if (!tok.isEmpty()) {
                        syllabus.addTopic(subj, tok);
                        topicField.clear();
                        refreshTabs.run();
                    }
                });

                Button removeSubjectBtn = new Button("Remove Subject");
                removeSubjectBtn.setOnAction(ev -> {
                    syllabus.removeSubject(subj);
                    refreshTabs.run();
                });

                content.getChildren().addAll(new HBox(8, topicField, addTopicBtn), removeSubjectBtn);
                t.setContent(new ScrollPane(content));
                tabPane.getTabs().add(t);
            }
        };

        addSubjectBtn.setOnAction(e -> {
            String s = newSubjectField.getText().trim();
            if (!s.isEmpty()) {
                syllabus.addSubject(s);
                newSubjectField.clear();
                refreshTabs.run();
            }
        });

        refreshTabs.run();
        page.setTop(top);
        page.setCenter(tabPane);
        root.setCenter(page);
    }

    // ---------------- Quiz ----------------
    private void showQuiz() {
        VBox page = new VBox(12);
        page.setPadding(new Insets(16));
        Label title = new Label("❓ Quiz Center");
        title.setStyle("-fx-font-size:16px; -fx-font-weight:bold;");

        // union of subjects from syllabus and quiz
        Set<String> subjects = new TreeSet<>();
        subjects.addAll(syllabus.getSubjects());
        subjects.addAll(quiz.getSubjects());

        ListView<String> subjectList = new ListView<>();
        subjectList.getItems().addAll(subjects);

        // Controls
        Button takeBtn = new Button("Take Quiz");
        Button addQBtn = new Button("Add Question");
        Button manageBtn = new Button("Manage Questions");

        takeBtn.setOnAction(e -> {
            String subj = subjectList.getSelectionModel().getSelectedItem();
            if (subj == null || subj.trim().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Select a subject first.");
                return;
            }
            startQuizForSubject(subj);
        });

        addQBtn.setOnAction(e -> {
            String subj = subjectList.getSelectionModel().getSelectedItem();
            if (subj == null || subj.trim().isEmpty()) {
                TextInputDialog dlg = new TextInputDialog();
                dlg.setHeaderText("Enter subject name to add question under:");
                dlg.showAndWait().ifPresent(s -> {
                    if (!s.trim().isEmpty()) showAddQuestionDialog(s.trim());
                });
            } else showAddQuestionDialog(subj);
        });

        manageBtn.setOnAction(e -> {
            String subj = subjectList.getSelectionModel().getSelectedItem();
            if (subj == null || subj.trim().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Select a subject to manage.");
                return;
            }
            showManageQuestionsDialog(subj);
        });

        page.getChildren().addAll(title, new Label("Select Subject:"), subjectList, new HBox(8, takeBtn, addQBtn, manageBtn));
        root.setCenter(page);
    }

    // Add question dialog
    private void showAddQuestionDialog(String subject) {
        Stage stage = new Stage();
        stage.setTitle("Add Question - " + subject);
        VBox v = new VBox(8);
        v.setPadding(new Insets(12));

        TextField qField = new TextField();
        qField.setPromptText("Question text");

        List<TextField> opts = new ArrayList<>();
        List<CheckBox> correct = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            TextField tf = new TextField();
            tf.setPromptText("Option " + (i + 1));
            opts.add(tf);
            correct.add(new CheckBox("Correct"));
        }

        CheckBox multiple = new CheckBox("Multiple choice (select more than one)");
        Button save = new Button("Save");
        Label status = new Label();

        save.setOnAction(e -> {
            String qtext = qField.getText().trim();
            if (qtext.isEmpty()) { status.setText("Enter question text."); return; }

            List<String> options = new ArrayList<>();
            Set<Integer> corr = new HashSet<>();
            for (int i = 0; i < opts.size(); i++) {
                String t = opts.get(i).getText().trim();
                if (!t.isEmpty()) {
                    options.add(t);
                    if (correct.get(i).isSelected()) corr.add(options.size() - 1);
                }
            }

            if (options.isEmpty() || corr.isEmpty()) { status.setText("Enter options and mark at least one correct answer."); return; }

            Quiz.Question q = new Quiz.Question(qtext, options, corr, multiple.isSelected());
            quiz.addQuestion(subject, q);
            status.setText("Saved.");
            stage.close();
        });

        v.getChildren().add(new Label("Question:"));
        v.getChildren().add(qField);
        v.getChildren().add(new Label("Options (up to 4):"));
        for (int i = 0; i < opts.size(); i++) v.getChildren().add(new HBox(8, opts.get(i), correct.get(i)));
        v.getChildren().addAll(multiple, save, status);

        stage.setScene(new Scene(new ScrollPane(v), 520, 420));
        stage.show();
    }

    // Manage questions dialog
    private void showManageQuestionsDialog(String subject) {
        Stage stage = new Stage();
        stage.setTitle("Manage Questions - " + subject);
        VBox v = new VBox(10);
        v.setPadding(new Insets(12));

        List<Quiz.Question> questions = quiz.getQuestions(subject);
        ListView<String> qList = new ListView<>();
        for (int i = 0; i < questions.size(); i++) qList.getItems().add((i + 1) + ". " + questions.get(i).getQuestionText());

        Button deleteBtn = new Button("Delete Selected");
        deleteBtn.setOnAction(e -> {
            int idx = qList.getSelectionModel().getSelectedIndex();
            if (idx >= 0) {
                quiz.removeQuestion(subject, idx);
                qList.getItems().remove(idx);
            }
        });

        v.getChildren().addAll(new Label("Questions for " + subject), qList, deleteBtn);
        stage.setScene(new Scene(v, 560, 400));
        stage.show();
    }

    // ---------------- Start Quiz ----------------
    private void startQuizForSubject(String subject) {
        List<Quiz.Question> questions = new ArrayList<>(quiz.getQuestions(subject));
        if (questions.isEmpty()) {
            showAlert(Alert.AlertType.INFORMATION, "No questions available for " + subject);
            return;
        }
        // questions are already randomized in Quiz.getQuestions() (it shuffles)

        Stage stage = new Stage();
        stage.setTitle("Quiz: " + subject);

        Map<Integer, Set<Integer>> userAnswers = new HashMap<>();
        final int[] index = {0};

        VBox container = new VBox(12);
        container.setPadding(new Insets(12));

        Label qLabel = new Label();
        VBox optionBox = new VBox(6);
        Button nextBtn = new Button("Next");
        Button finishBtn = new Button("Finish");
        finishBtn.setDisable(true);

        Runnable load = () -> {
            optionBox.getChildren().clear();
            Quiz.Question q = questions.get(index[0]);
            qLabel.setText((index[0] + 1) + ". " + q.getQuestionText());

            if (q.isMultipleChoice()) {
                List<CheckBox> boxes = new ArrayList<>();
                for (int i = 0; i < q.getOptions().size(); i++) {
                    CheckBox cb = new CheckBox(q.getOptions().get(i));
                    boxes.add(cb);
                    optionBox.getChildren().add(cb);
                }
                // restore previous if any
                Set<Integer> prev = userAnswers.get(index[0]);
                if (prev != null) for (int p : prev) if (p >= 0 && p < boxes.size()) boxes.get(p).setSelected(true);

            } else {
                ToggleGroup tg = new ToggleGroup();
                for (int i = 0; i < q.getOptions().size(); i++) {
                    RadioButton rb = new RadioButton(q.getOptions().get(i));
                    rb.setToggleGroup(tg);
                    optionBox.getChildren().add(rb);
                }
                // restore previous
                Set<Integer> prev = userAnswers.get(index[0]);
                if (prev != null && !prev.isEmpty()) {
                    int sel = prev.iterator().next();
                    if (sel >= 0 && sel < optionBox.getChildren().size()) {
                        ((RadioButton) optionBox.getChildren().get(sel)).setSelected(true);
                    }
                }
            }
        };

        load.run();

        nextBtn.setOnAction(e -> {
        	if (index[0] >= 0 && index[0] < questions.size()) {
        	    saveCurrentSelection(questions.get(index[0]), optionBox, userAnswers, index[0]);
        	}

            index[0]++;
            if (index[0] < questions.size()) {
                load.run();
            } else {
                nextBtn.setDisable(true);
                finishBtn.setDisable(false);
            }
        });

        finishBtn.setOnAction(e -> {
        	if (index[0] >= 0 && index[0] < questions.size()) {
        	    saveCurrentSelection(questions.get(index[0]), optionBox, userAnswers, index[0]);
        	}


            // compute score
            int correctCount = 0;
            for (int i = 0; i < questions.size(); i++) {
                Quiz.Question qq = questions.get(i);
                Set<Integer> user = userAnswers.getOrDefault(i, new HashSet<>());
                if (user.equals(qq.getCorrectIndexes())) correctCount++;
            }

            // record
            quizHistory.addRecord(subject, correctCount, questions.size());

            // show review
            showQuizReview(subject, questions, userAnswers);

            // refresh progress and improvements UI
            refreshProgress(progressListView);
            // If improvements page is visible, rebuild it:
            // simple approach: call showImprovements to refresh
            if (root.getCenter() instanceof VBox v && !v.getChildren().isEmpty() && v.getChildren().get(0) instanceof Label lbl && lbl.getText().contains("Improvements")) {
                showImprovements();
            }

            stage.close();
        });

        HBox buttons = new HBox(8, nextBtn, finishBtn);
        container.getChildren().addAll(qLabel, new ScrollPane(optionBox), buttons);

        stage.setScene(new Scene(container, 600, 420));
        stage.show();
    }

    private void saveCurrentSelection(Quiz.Question q, VBox optionBox, Map<Integer, Set<Integer>> userAnswers, int qIndex) {
        Set<Integer> selected = new HashSet<>();
        if (q.isMultipleChoice()) {
            for (int i = 0; i < optionBox.getChildren().size(); i++) {
                if (optionBox.getChildren().get(i) instanceof CheckBox cb && cb.isSelected()) {
                    selected.add(i);
                }
            }
        } else {
            for (int i = 0; i < optionBox.getChildren().size(); i++) {
                if (optionBox.getChildren().get(i) instanceof RadioButton rb && rb.isSelected()) {
                    selected.add(i);
                }
            }
        }
        userAnswers.put(qIndex, selected);
    }

    // ---------------- Review ----------------
    private void showQuizReview(String subject, List<Quiz.Question> questions, Map<Integer, Set<Integer>> userAnswers) {
        Stage stage = new Stage();
        stage.setTitle("Review - " + subject);

        VBox v = new VBox(10);
        v.setPadding(new Insets(12));
        Label title = new Label("Quiz Review — " + subject);
        title.setStyle("-fx-font-size:14px; -fx-font-weight:bold;");

        v.getChildren().add(title);

        for (int i = 0; i < questions.size(); i++) {
            Quiz.Question q = questions.get(i);
            Label qLabel = new Label((i + 1) + ". " + q.getQuestionText());

            Set<Integer> user = userAnswers.getOrDefault(i, Collections.emptySet());
            List<String> userText = new ArrayList<>();
            for (int idx : user) if (idx >= 0 && idx < q.getOptions().size()) userText.add(q.getOptions().get(idx));

            List<String> correctTextList = new ArrayList<>();
            for (int idx : q.getCorrectIndexes()) if (idx >= 0 && idx < q.getOptions().size()) correctTextList.add(q.getOptions().get(idx));

            Label userLabel = new Label("Your answer: " + (userText.isEmpty() ? "—" : String.join(", ", userText)));
            Label correctLabel = new Label("Correct answer: " + String.join(", ", correctTextList));

            if (user.equals(q.getCorrectIndexes())) {
                qLabel.setStyle("-fx-text-fill: green;");
            } else {
                qLabel.setStyle("-fx-text-fill: red;");
            }

            VBox qbox = new VBox(4, qLabel, userLabel, correctLabel);
            qbox.setStyle("-fx-padding:8; -fx-background-color: #f7f7f7; -fx-border-color:#e0e0e0;");
            v.getChildren().add(qbox);
        }

        Button close = new Button("Close");
        close.setOnAction(e -> stage.close());
        v.getChildren().add(close);

        stage.setScene(new Scene(new ScrollPane(v), 700, 500));
        stage.show();
    }

    // ---------------- Progress ----------------
    private void showProgress() {
        VBox page = new VBox(12);
        page.setPadding(new Insets(12));

        Label title = new Label("📊 Progress");
        title.setStyle("-fx-font-size:16px; -fx-font-weight:bold;");

        refreshProgress(progressListView);

        // Line chart attempts vs score
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Attempt");
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Score");

        LineChart<String, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Quiz Progress Over Attempts");
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Score");

        List<QuizHistory.Record> recs = quizHistory.getRecords();
        int attempt = 1;
        for (QuizHistory.Record r : recs) {
            series.getData().add(new XYChart.Data<>("A" + attempt, r.getCorrect()));
            attempt++;
        }
        lineChart.getData().add(series);

        Button clearBtn = new Button("Clear History");
        clearBtn.setOnAction(e -> {
            quizHistory.clearAll();
            refreshProgress(progressListView);
            lineChart.getData().clear();
            // update improvements as well
            showImprovements();
        });

        page.getChildren().addAll(title, progressListView, lineChart, clearBtn);
        root.setCenter(page);
    }

    private void refreshProgress(ListView<String> lv) {
        lv.getItems().clear();
        for (QuizHistory.Record r : quizHistory.getRecords()) {
            lv.getItems().add(r.subject + " → " + r.correct + "/" + r.total);
        }
    }

    // ---------------- Improvements ----------------
    private void showImprovements() {
        VBox page = new VBox(12);
        page.setPadding(new Insets(12));
        Label title = new Label("⚡ Improvements");
        title.setStyle("-fx-font-size:16px; -fx-font-weight:bold;");

        ListView<String> suggestions = new ListView<>();

        // build average % by subject
        Map<String, List<Integer>> subjScores = new HashMap<>();
        for (QuizHistory.Record r : quizHistory.getRecords()) {
            int pct = (int) Math.round(r.correct * 100.0 / Math.max(1, r.total));
            subjScores.computeIfAbsent(r.subject, k -> new ArrayList<>()).add(pct);
        }

        // bar chart
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Average %");
        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        chart.setTitle("Average score per subject");
        chart.setLegendVisible(false);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for (Map.Entry<String, List<Integer>> en : subjScores.entrySet()) {
            int avg = (int) en.getValue().stream().mapToInt(i -> i).average().orElse(0);
            series.getData().add(new XYChart.Data<>(en.getKey(), avg));
            if (avg < 50) suggestions.getItems().add(en.getKey() + " → Needs improvement. Revise topics.");
            else if (avg < 75) suggestions.getItems().add(en.getKey() + " → Good, practice more.");
            else suggestions.getItems().add(en.getKey() + " → Excellent performance!");
        }
        chart.getData().add(series);

        page.getChildren().addAll(title, chart, new Label("Suggestions:"), suggestions);
        root.setCenter(page);
    }

    // ---------------- Utilities ----------------
    private void showAlert(Alert.AlertType t, String text) {
        Alert a = new Alert(t, text, ButtonType.OK);
        a.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
