# CLIMP_UP

CLIMP_UP is a JavaFX-based student productivity and learning management application designed to help students organize their studies, track syllabus completion, take quizzes, monitor progress, and identify areas for improvement.

## Features

### Student Profile Management

* Create and update student profiles
* Store:

  * Name
  * Class
  * Age
  * School
* Profile data is saved locally

### Timetable / Study Planner

* Add study schedules
* Store:

  * Subject
  * Date
  * Time
  * Notes
* View study history
* Clear all timetable entries

### Syllabus Manager

* Create subjects
* Add topics under subjects
* Mark topics as completed
* Remove subjects
* Track syllabus completion progress

### Quiz System

* Create custom quizzes for each subject
* Support for:

  * Single-choice questions
  * Multiple-choice questions
* Add, manage, and delete questions
* Review quiz answers after completion

### Progress Tracking

* Store quiz history
* Display performance statistics
* Visualize scores using JavaFX charts

### Improvement Suggestions

* Analyze quiz performance
* Generate recommendations for weak subjects
* Highlight areas requiring additional study

## Technologies Used

* Java 21
* JavaFX 21
* Ikonli FontAwesome Icons
* File-based Data Storage
* VS Code

## Required Libraries

### JavaFX SDK

* javafx.base
* javafx.controls
* javafx.fxml
* javafx.graphics
* javafx.media
* javafx.swing
* javafx.web

### Additional Libraries

* ikonli-core-12.3.1.jar
* ikonli-javafx-12.3.1.jar
* ikonli-fontawesome5-pack-12.3.1.jar
* fontawesomefx-8.9.jar

## Project Structure

```text
src/
├── App.java
├── Student.java
├── Timetable.java
├── Syllabus.java
├── Quiz.java
├── QuizHistory.java
└── dark-theme.css
```

## Data Files

The application stores data locally using text files.

```text
profile.txt
timetable.txt
quiz.txt
quizhistory.txt
syllabus.txt
```

## Installation

### Configure JavaFX

Download JavaFX SDK 21 and update your VM arguments:

```bash
--module-path "PATH_TO_JAVAFX/lib" --add-modules javafx.controls,javafx.fxml
```

Example:

```bash
--module-path "C:/javafx-sdk-21/lib" --add-modules javafx.controls,javafx.fxml
```

### Run

Compile and run using Java 21 and JavaFX 21.

## Screenshots

Add screenshots of:

* Profile Page
* Timetable Page
* Syllabus Manager
* Quiz Center
* Progress Dashboard
* Improvements Dashboard

## Future Enhancements

* Multiple user profiles
* Login system
* Database integration (MySQL)
* Cloud synchronization
* Study reminders and notifications
* Export reports as PDF
* Attendance tracking

## Author

Developed as an academic JavaFX project.

## License

This project is intended for educational purposes.