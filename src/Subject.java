import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public class Subject {

    private String subjectName;
    private int studyHours;
    private String examDate;
    private String difficulty;

    public Subject(String subjectName, int studyHours) {
        this(subjectName, studyHours, "", "Medium");
    }

    public Subject(String subjectName, int studyHours, String examDate, String difficulty) {
        this.subjectName = subjectName;
        this.studyHours = studyHours;
        this.examDate = (examDate == null) ? "" : examDate.trim();
        this.difficulty = (difficulty == null || difficulty.trim().isEmpty()) ? "Medium" : difficulty.trim();
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getStudyHours() {
        return studyHours;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public void setStudyHours(int studyHours) {
        this.studyHours = studyHours;
    }

    public String getExamDate() {
        return examDate;
    }

    public void setExamDate(String examDate) {
        this.examDate = (examDate == null) ? "" : examDate.trim();
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = (difficulty == null || difficulty.trim().isEmpty()) ? "Medium" : difficulty.trim();
    }

    public boolean hasExamDate() {
        return examDate != null && !examDate.trim().isEmpty();
    }

    public Long getDaysUntilExam() {
        if (!hasExamDate()) {
            return null;
        }
        try {
            LocalDate exam = LocalDate.parse(examDate);
            LocalDate today = LocalDate.now();
            return ChronoUnit.DAYS.between(today, exam);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public String getCountdownText() {
        Long days = getDaysUntilExam();
        if (days == null) {
            return "No exam date set";
        }
        if (days == 0) {
            return "Today!";
        } else if (days == 1) {
            return "Tomorrow (1 day left)";
        } else if (days > 1) {
            return days + " days left";
        } else if (days == -1) {
            return "Passed (yesterday)";
        } else {
            return "Passed (" + Math.abs(days) + " days ago)";
        }
    }

    public String getPriority() {
        Long days = getDaysUntilExam();
        if (days == null) {
            return "NONE";
        }
        if (days < 0) {
            return "PASSED";
        }
        if (days <= 3) {
            return "URGENT";
        }
        boolean isHard = difficulty.equalsIgnoreCase("Hard");
        boolean isMedium = difficulty.equalsIgnoreCase("Medium");

        if (days <= 7) {
            return (isHard || isMedium) ? "HIGH" : "MEDIUM";
        } else if (days <= 14) {
            if (isHard) return "HIGH";
            if (isMedium) return "MEDIUM";
            return "LOW";
        } else {
            return isHard ? "MEDIUM" : "LOW";
        }
    }

    public void displayDetails() {
        System.out.println("Subject: " + subjectName);
        System.out.println("Planned hours: " + studyHours);
        if (hasExamDate()) {
            System.out.println("Exam date: " + examDate + " (" + getCountdownText() + ")");
            System.out.println("Difficulty: " + difficulty);
            System.out.println("Priority: " + getPriority());
        }
    }
}
