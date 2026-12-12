import java.io.*;
import java.util.ArrayList;

public class StudyPlanner {

    private ArrayList<Subject> subjects = new ArrayList<>();
    private ArrayList<StudySession> sessions = new ArrayList<>();
    private int dailyTarget = 4;


    public void addSubject(String name, int hours) {
        addSubject(name, hours, "", "Medium");
    }

    public void addSubject(String name, int hours, String examDate, String difficulty) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Subject name cannot be empty.");
            return;
        }

        if (hours <= 0) {
            System.out.println("Hours must be positive.");
            return;
        }

        if (subjectExists(name.trim())) {
            System.out.println("This subject already exists.");
            return;
        }

        Subject subject = new Subject(name.trim(), hours, examDate, difficulty);
        subjects.add(subject);
        System.out.println("Subject added successfully!");
    }


    public void viewSubjects() {
        if (subjects.isEmpty()) {
            System.out.println("No subjects added yet.");
            return;
        }

        for (Subject subject : subjects) {
            subject.displayDetails();
            System.out.println("--------------------");
        }
    }

    public void showSummary() {
            int totalHours = 0;

            for (Subject subject : subjects) {
                totalHours += subject.getStudyHours();
            }

            int completedCount = 0;

            for (StudySession session : sessions) {
                if (session.isCompleted()) {
                    completedCount++;
                }
            }

            int pendingCount = sessions.size() - completedCount;

            double progress = 0;

            if (!sessions.isEmpty()) {
                progress = (completedCount * 100.0) / sessions.size();
            }

            System.out.println("\n=== STUDY SUMMARY ===");
            System.out.println("Total subjects: " + subjects.size());
            System.out.println("Total planned hours: " + totalHours);
            System.out.println("Total sessions: " + sessions.size());
            System.out.println("Completed sessions: " + completedCount);
            System.out.println("Pending sessions: " + pendingCount);
            System.out.printf("Study progress: %.2f%%%n", progress);
        }



    public void addSession(String name, int duration) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Subject name cannot be empty.");
            return;
        }

        if (duration <= 0) {
            System.out.println("Duration must be positive.");
            return;
        }

        if (!subjectExists(name.trim())) {
            System.out.println("Please add this subject first.");
            return;
        }

        StudySession session =
                new StudySession(name.trim(), duration);

        sessions.add(session);
        System.out.println("Study session added successfully!");
    }


    public void viewSessions() {
        if (sessions.isEmpty()) {
            System.out.println("No study sessions added yet.");
            return;
        }

        for (int i = 0; i < sessions.size(); i++) {
            System.out.println("\nSession " + (i + 1));
            sessions.get(i).displaySession();
        }
    }

    public void completeSession(int number) {
        if (number < 1 || number > sessions.size()) {
            System.out.println("Invalid session number.");
            return;
        }

        StudySession session = sessions.get(number - 1);

        if (session.isCompleted()) {
            System.out.println("This session is already completed.");
        } else {
            session.markCompleted();
            System.out.println("Session marked as completed!");
        }
    }

    public void recordCompletedFocusSession(String subjectName, int hours) {
        if (subjectName == null || subjectName.trim().isEmpty() || hours <= 0) {
            return;
        }
        StudySession session = new StudySession(subjectName.trim(), hours);
        session.markCompleted();
        sessions.add(session);
    }

    public void saveData() {
        try (PrintWriter writer =
                     new PrintWriter(new FileWriter("studydata.txt"))) {

            for (Subject subject : subjects) {
                writer.println("SUBJECT|"
                        + subject.getSubjectName() + "|"
                        + subject.getStudyHours() + "|"
                        + (subject.getExamDate() == null ? "" : subject.getExamDate()) + "|"
                        + subject.getDifficulty());
            }

            for (StudySession session : sessions) {
                writer.println("SESSION|"
                        + session.getSubjectName() + "|"
                        + session.getDuration() + "|"
                        + session.isCompleted());
            }
            writer.println("TARGET|" + dailyTarget);

            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public void loadData() {
        File file = new File("studydata.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split("\\|");

                if (data[0].equals("SUBJECT") && data.length >= 3) {
                    String name = data[1];
                    int hours = Integer.parseInt(data[2]);
                    String examDate = (data.length >= 4) ? data[3] : "";
                    String difficulty = (data.length >= 5) ? data[4] : "Medium";
                    addSubjectFromFile(name, hours, examDate, difficulty);
                } else if (data[0].equals("SESSION") && data.length == 4) {
                    StudySession session = new StudySession(
                            data[1],
                            Integer.parseInt(data[2]));

                    if (Boolean.parseBoolean(data[3])) {
                        session.markCompleted();
                    }

                    sessions.add(session);
                } else if (data[0].equals("TARGET") && data.length == 2) {
                    int savedTarget = Integer.parseInt(data[1]);

                    if (savedTarget > 0) {
                        dailyTarget = savedTarget;
                    }
                }
            }

            System.out.println("Saved data loaded successfully!");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    private void addSubjectFromFile(String name, int hours) {
        addSubjectFromFile(name, hours, "", "Medium");
    }

    private void addSubjectFromFile(String name, int hours, String examDate, String difficulty) {
        subjects.add(new Subject(name, hours, examDate, difficulty));
    }

    private boolean subjectExists(String name) {
        for (Subject subject : subjects) {
            if (subject.getSubjectName().equalsIgnoreCase(name)) {
                return true;
            }
        }

        return false;
    }

    public Subject getSubject(String name) {
        if (name == null) {
            return null;
        }
        for (Subject subject : subjects) {
            if (subject.getSubjectName().equalsIgnoreCase(name.trim())) {
                return subject;
            }
        }
        return null;
    }

    public int countSessionsForSubject(String name) {
        if (name == null) {
            return 0;
        }
        int count = 0;
        for (StudySession session : sessions) {
            if (session.getSubjectName().equalsIgnoreCase(name.trim())) {
                count++;
            }
        }
        return count;
    }

    public boolean updateSubject(String oldName, String newName, int newHours) {
        Subject target = getSubject(oldName);
        if (target == null) {
            return false;
        }
        return updateSubject(oldName, newName, newHours, target.getExamDate(), target.getDifficulty());
    }

    public boolean updateSubject(String oldName, String newName, int newHours, String examDate, String difficulty) {
        if (oldName == null || newName == null || newName.trim().isEmpty() || newHours <= 0) {
            return false;
        }

        Subject target = getSubject(oldName);
        if (target == null) {
            return false;
        }

        String trimmedNew = newName.trim();
        if (!oldName.trim().equalsIgnoreCase(trimmedNew) && subjectExists(trimmedNew)) {
            return false;
        }

        target.setSubjectName(trimmedNew);
        target.setStudyHours(newHours);
        target.setExamDate(examDate);
        target.setDifficulty(difficulty);

        if (!oldName.trim().equalsIgnoreCase(trimmedNew)) {
            for (StudySession session : sessions) {
                if (session.getSubjectName().equalsIgnoreCase(oldName.trim())) {
                    session.setSubjectName(trimmedNew);
                }
            }
        }

        return true;
    }

    public ArrayList<Subject> getUpcomingExamsSorted() {
        ArrayList<Subject> examSubjects = new ArrayList<>();
        for (Subject s : subjects) {
            if (s.hasExamDate()) {
                examSubjects.add(s);
            }
        }

        examSubjects.sort((s1, s2) -> {
            Long d1 = s1.getDaysUntilExam();
            Long d2 = s2.getDaysUntilExam();

            if (d1 == null && d2 == null) return 0;
            if (d1 == null) return 1;
            if (d2 == null) return -1;

            boolean s1Upcoming = d1 >= 0;
            boolean s2Upcoming = d2 >= 0;

            if (s1Upcoming && !s2Upcoming) return -1;
            if (!s1Upcoming && s2Upcoming) return 1;

            if (s1Upcoming && s2Upcoming) {
                return Long.compare(d1, d2);
            } else {
                return Long.compare(d2, d1);
            }
        });

        return examSubjects;
    }

    public boolean deleteSubject(String name) {
        if (name == null) {
            return false;
        }

        Subject target = getSubject(name);
        if (target == null) {
            return false;
        }

        subjects.remove(target);
        // Cascade delete: remove all sessions that belong to this subject
        sessions.removeIf(session -> session.getSubjectName().equalsIgnoreCase(name.trim()));
        return true;
    }

    public void setDailyTarget(int hours) {
        if (hours <= 0) {
            System.out.println("Target must be positive.");
            return;
        }

        dailyTarget = hours;
        System.out.println("Daily target updated to "
                + dailyTarget + " hours.");
    }

    public void showDailyTarget() {
        int completedHours = 0;

        for (StudySession session : sessions) {
            if (session.isCompleted()) {
                completedHours += session.getDuration();
            }
        }

        System.out.println("\n=== DAILY STUDY TARGET ===");
        System.out.println("Daily target: " + dailyTarget + " hours");
        System.out.println("Completed study hours: " + completedHours);

        if (completedHours >= dailyTarget) {
            System.out.println("Congratulations! Target achieved.");
        } else {
            System.out.println("Remaining hours: "
                    + (dailyTarget - completedHours));
        }
    }

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public ArrayList<StudySession> getSessions() {
        return sessions;
    }
    public int getDailyTarget() {
        return dailyTarget;
    }

    public void resetData() {
        subjects.clear();
        sessions.clear();
        dailyTarget = 2;

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter("studydata.txt"))) {
            System.out.println("All data has been reset.");
        } catch (IOException e) {
            System.out.println("Error resetting data: " + e.getMessage());
        }
    }


}
