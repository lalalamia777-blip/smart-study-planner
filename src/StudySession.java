public class StudySession {

    private String subjectName;
    private int duration;
    private boolean completed;

    public StudySession(String subjectName, int duration) {
        this.subjectName = subjectName;
        this.duration = duration;
        this.completed = false;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public int getDuration() {
        return duration;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public void displaySession() {
        System.out.println("Subject: " + subjectName);
        System.out.println("Duration: " + duration + " hour(s)");
        System.out.println("Status: "
                + (completed ? "Completed" : "Pending"));
    }
}
