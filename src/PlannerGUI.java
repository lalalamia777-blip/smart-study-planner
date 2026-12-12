import javax.swing.*;
import java.awt.*;
import java.awt.Color;
import javax.swing.BorderFactory;

public class PlannerGUI extends JFrame {
    private final Color BG_COLOR = new Color(17, 24, 39);
    private final Color PANEL_COLOR = new Color(31, 41, 55);
    private final Color ACCENT_COLOR = new Color(124, 58, 237);
    private final Color TEXT_COLOR = new Color(243, 244, 246);
    private final Color MUTED_COLOR = new Color(209, 213, 219);

    private StudyPlanner planner;
    private JTextArea output;
    JProgressBar progressBar;
    private JScrollPane scrollPane;

    // Pomodoro Timer Fields
    private final int FOCUS_TIME_SECONDS = 25 * 60;
    private final int BREAK_TIME_SECONDS = 5 * 60;
    private javax.swing.Timer pomodoroTimer;
    private int timeRemainingSeconds = FOCUS_TIME_SECONDS;
    private boolean isBreakMode = false;
    private boolean isTimerRunning = false;
    private String selectedFocusSubject = "";
    private JLabel timerDisplayLabel;
    private JLabel timerModeLabel;
    private JProgressBar timerProgressBar;
    private JButton startResumeBtn;
    private JButton pauseBtn;
    private JButton stopResetBtn;
    private JComboBox<String> focusSubjectCombo;
    private JPanel focusPanel;

    public PlannerGUI() {
        planner = new StudyPlanner();
        planner.loadData();

        setTitle("Smart Study Planner");
        getContentPane().setBackground(BG_COLOR);
        setForeground(TEXT_COLOR);
        setSize(780, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                planner.saveData();
            }
        });
        setLocationRelativeTo(null);

        JLabel heading = new JLabel(
                "SMART STUDY PLANNER", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(TEXT_COLOR);
        heading.setBackground(BG_COLOR);
        heading.setOpaque(true);

        output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));

        heading.setOpaque(true);
        heading.setBackground(new Color(24, 45, 65));
        heading.setForeground(Color.WHITE);
        heading.setBorder(
                BorderFactory.createEmptyBorder(18, 10, 18, 10));

        output.setBackground(new Color(248, 250, 252));
        output.setForeground(new Color(35, 45, 55));
        output.setBorder(
                BorderFactory.createEmptyBorder(12, 12, 12, 12));
        output.setLineWrap(true);
        output.setWrapStyleWord(true);


        scrollPane = new JScrollPane(output);

        JButton addSubject = new JButton("Add Subject");
        JButton viewSubjects = new JButton("View Subjects");
        JButton editSubject = new JButton("Edit Subject");
        JButton deleteSubject = new JButton("Delete Subject");
        JButton addSession = new JButton("Add Session");
        JButton viewSessions = new JButton("View Sessions");
        JButton completeSession = new JButton("Complete Session");
        JButton focusModeButton = new JButton("Focus Mode (Pomodoro)");
        JButton summary = new JButton("View Progress");
        JButton setTarget = new JButton("Set Daily Target");
        JButton viewTarget = new JButton("View Daily Target");
        JButton subjectProgressButton =
                new JButton("Subject-wise Progress");
        JButton dashboardButton =
                new JButton("Dashboard");
        JButton resetButton = new JButton("Reset All Data");
        JButton saveExit = new JButton("Save & Exit");

        // 14 Operational Buttons in a balanced 7x2 grid
        JPanel buttonsGrid = new JPanel(new GridLayout(7, 2, 8, 8));
        buttonsGrid.setBackground(BG_COLOR);
        buttonsGrid.setOpaque(true);

        buttonsGrid.add(addSubject);
        buttonsGrid.add(viewSubjects);
        buttonsGrid.add(editSubject);
        buttonsGrid.add(deleteSubject);
        buttonsGrid.add(addSession);
        buttonsGrid.add(viewSessions);
        buttonsGrid.add(completeSession);
        buttonsGrid.add(focusModeButton);
        buttonsGrid.add(summary);
        buttonsGrid.add(subjectProgressButton);
        buttonsGrid.add(setTarget);
        buttonsGrid.add(viewTarget);
        buttonsGrid.add(dashboardButton);
        buttonsGrid.add(resetButton);

        styleButton(addSubject);
        styleButton(viewSubjects);
        styleButton(editSubject);
        styleButton(deleteSubject);
        styleButton(addSession);
        styleButton(viewSessions);
        styleButton(completeSession);
        styleButton(focusModeButton);
        styleButton(summary);
        styleButton(subjectProgressButton);
        styleButton(setTarget);
        styleButton(viewTarget);
        styleButton(dashboardButton);
        styleButton(resetButton);

        // Centered / Full-width Save & Exit button
        styleButton(saveExit);
        saveExit.setBackground(new Color(55, 48, 85));
        saveExit.setForeground(new Color(230, 224, 255));

        // Combined Menu Panel (7x2 Grid + Full-Width Save & Exit)
        JPanel menuPanel = new JPanel(new BorderLayout(0, 8));
        menuPanel.setBackground(BG_COLOR);
        menuPanel.setOpaque(true);
        menuPanel.setBorder(BorderFactory.createEmptyBorder(6, 12, 10, 12));
        menuPanel.add(buttonsGrid, BorderLayout.CENTER);
        menuPanel.add(saveExit, BorderLayout.SOUTH);

        // Slim Toggle Button to hide/show the menu
        JButton toggleMenuBtn = new JButton("▼ Hide Action Menu");
        toggleMenuBtn.setFont(new Font("Arial", Font.BOLD, 11));
        toggleMenuBtn.setBackground(new Color(24, 32, 45));
        toggleMenuBtn.setForeground(new Color(196, 181, 253));
        toggleMenuBtn.setFocusPainted(false);
        toggleMenuBtn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 1, 0, new Color(45, 55, 75)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        toggleMenuBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        toggleMenuBtn.addActionListener(e -> {
            boolean isVisible = menuPanel.isVisible();
            menuPanel.setVisible(!isVisible);
            toggleMenuBtn.setText(!isVisible ? "▼ Hide Action Menu" : "▲ Show Action Menu (Click to view controls)");
            revalidate();
            repaint();
        });

        // Bottom Container holding Toggle Bar + Menu
        JPanel bottomContainer = new JPanel(new BorderLayout());
        bottomContainer.setBackground(BG_COLOR);
        bottomContainer.add(toggleMenuBtn, BorderLayout.NORTH);
        bottomContainer.add(menuPanel, BorderLayout.CENTER);

        getContentPane().setBackground(
                new Color(235, 241, 245));
        add(heading, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomContainer, BorderLayout.SOUTH);

        addSubject.addActionListener(e -> {
            showOutput();
            addSubject();
        });
        viewSubjects.addActionListener(e -> {
            showOutput();
            viewSubjects();
        });
        editSubject.addActionListener(e -> {
            showOutput();
            editSubject();
        });
        deleteSubject.addActionListener(e -> {
            showOutput();
            deleteSubject();
        });
        addSession.addActionListener(e -> {
            showOutput();
            addSession();
        });
        viewSessions.addActionListener(e -> {
            showOutput();
            viewSessions();
        });
        completeSession.addActionListener(e -> {
            showOutput();
            completeSession();
        });
        focusModeButton.addActionListener(e -> {
            showFocusMode();
        });
        summary.addActionListener(e -> {
            showOutput();
            showSummary();
        });
        setTarget.addActionListener(e -> {
            showOutput();
            setDailyTarget();
        });
        viewTarget.addActionListener(e -> {
            showOutput();
            showDailyTarget();
        });
        subjectProgressButton.addActionListener(
                e -> {
                    showOutput();
                    showSubjectProgress();
                });

        dashboardButton.addActionListener(e -> {
            showOutput();
            showDashboard();
        });


        progressBar = new JProgressBar(0, 100);
        progressBar.setBackground(new Color(24, 32, 45));
        progressBar.setForeground(new Color(139, 126, 200));
        progressBar.setStringPainted(true);
        progressBar.setBorderPainted(false);
        progressBar.setValue(0);
        progressBar.setPreferredSize(new Dimension(progressBar.getPreferredSize().width, 20));
        progressBar.setVisible(false);

        JPanel topPanel = new JPanel(new BorderLayout(0, 4));
        topPanel.setBackground(BG_COLOR);
        topPanel.add(heading, BorderLayout.CENTER);
        topPanel.add(progressBar, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        styleButton(resetButton);

        resetButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "This will delete all subjects, study sessions, and reset your daily target. Continue?",
                    "Confirm Reset",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (choice == JOptionPane.YES_OPTION) {
                planner.resetData();

                output.setText("All data has been reset.");

                progressBar.setValue(0);

                JOptionPane.showMessageDialog(
                        this,
                        "All data has been reset successfully."
                );
            }
        });



        saveExit.addActionListener(e -> {
            planner.saveData();
            dispose();
        });

        output.setText(
                "Welcome!\nChoose an option below to begin.");
        output.setBackground(PANEL_COLOR);
        output.setForeground(TEXT_COLOR);
        output.setCaretColor(TEXT_COLOR);
        getContentPane().setBackground(BG_COLOR);

        for (Component component : getContentPane().getComponents()) {
            if (component instanceof JPanel) {
                component.setBackground(BG_COLOR);
                ((JPanel) component).setOpaque(true);
            }
        }

        revalidate();
        repaint();
    }


    private void styleButton(JButton button) {
        button.setBackground(new Color(45, 45, 70));
        button.setForeground(new Color(220, 214, 255));
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(true);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(75, 70, 105)),
                BorderFactory.createEmptyBorder(11, 15, 11, 15)
        ));
        button.setBorder(
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
        );
    }



    private void addSubject() {
        String name = JOptionPane.showInputDialog(
                this, "Enter subject name:");

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        String value = JOptionPane.showInputDialog(
                this, "Enter planned study hours:");

        if (value == null) {
            return;
        }

        try {
            int hours = Integer.parseInt(value.trim());

            if (hours <= 0) {
                JOptionPane.showMessageDialog(
                        this, "Hours must be positive.");
                return;
            }

            String[] difficulties = {"Easy", "Medium", "Hard"};
            String difficulty = (String) JOptionPane.showInputDialog(
                    this,
                    "Select subject difficulty:",
                    "Subject Difficulty",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    difficulties,
                    difficulties[1]
            );

            if (difficulty == null) {
                difficulty = "Medium";
            }

            String dateInput = JOptionPane.showInputDialog(
                    this,
                    "Enter exam date (YYYY-MM-DD) or leave blank if not scheduled:"
            );

            String examDate = "";
            if (dateInput != null && !dateInput.trim().isEmpty()) {
                String trimmedDate = dateInput.trim();
                try {
                    java.time.LocalDate.parse(trimmedDate);
                    examDate = trimmedDate;
                } catch (java.time.format.DateTimeParseException e) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid date format. Expected YYYY-MM-DD (e.g. 2026-11-20).\nExam date skipped for now (you can add it later via Edit Subject).",
                            "Date Notice",
                            JOptionPane.WARNING_MESSAGE
                    );
                }
            }

            planner.addSubject(name.trim(), hours, examDate, difficulty);
            planner.saveData();
            viewSubjects();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this, "Please enter a valid whole number.");
        }
    }

    private void viewSubjects() {
        StringBuilder text = new StringBuilder("YOUR SUBJECTS\n\n");

        if (planner.getSubjects().isEmpty()) {
            text.append("No subjects added yet.");
        }

        for (Subject s : planner.getSubjects()) {
            text.append("Subject: ")
                    .append(s.getSubjectName())
                    .append("\nPlanned hours: ")
                    .append(s.getStudyHours())
                    .append("\nDifficulty: ")
                    .append(s.getDifficulty());

            if (s.hasExamDate()) {
                text.append("\nExam date: ")
                        .append(s.getExamDate())
                        .append(" (")
                        .append(s.getCountdownText())
                        .append(")")
                        .append("\nPriority: ")
                        .append(s.getPriority());
            } else {
                text.append("\nExam date: Not scheduled");
            }

            text.append("\n----------------------\n");
        }

        output.setText(text.toString());
    }

    private void editSubject() {
        if (planner.getSubjects().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "No subjects available to edit.");
            return;
        }

        String[] names = planner.getSubjects().stream()
                .map(Subject::getSubjectName)
                .toArray(String[]::new);

        String selectedName = (String) JOptionPane.showInputDialog(
                this,
                "Select a subject to edit:",
                "Edit Subject",
                JOptionPane.QUESTION_MESSAGE,
                null,
                names,
                names[0]
        );

        if (selectedName == null) {
            return;
        }

        Subject current = planner.getSubject(selectedName);
        if (current == null) {
            return;
        }

        String newName = JOptionPane.showInputDialog(
                this,
                "Enter new subject name:",
                current.getSubjectName()
        );

        if (newName == null || newName.trim().isEmpty()) {
            return;
        }

        String hoursValue = JOptionPane.showInputDialog(
                this,
                "Enter planned study hours:",
                current.getStudyHours()
        );

        if (hoursValue == null) {
            return;
        }

        try {
            int newHours = Integer.parseInt(hoursValue.trim());
            if (newHours <= 0) {
                JOptionPane.showMessageDialog(
                        this, "Hours must be positive.");
                return;
            }

            String[] difficulties = {"Easy", "Medium", "Hard"};
            int defaultIdx = 1;
            if ("Easy".equalsIgnoreCase(current.getDifficulty())) defaultIdx = 0;
            else if ("Hard".equalsIgnoreCase(current.getDifficulty())) defaultIdx = 2;

            String newDifficulty = (String) JOptionPane.showInputDialog(
                    this,
                    "Select subject difficulty:",
                    "Edit Difficulty",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    difficulties,
                    difficulties[defaultIdx]
            );

            if (newDifficulty == null) {
                newDifficulty = current.getDifficulty();
            }

            String dateInput = JOptionPane.showInputDialog(
                    this,
                    "Enter exam date (YYYY-MM-DD) or leave empty:",
                    current.getExamDate()
            );

            String newExamDate = current.getExamDate();
            if (dateInput != null) {
                String trimmedDate = dateInput.trim();
                if (trimmedDate.isEmpty()) {
                    newExamDate = "";
                } else {
                    try {
                        java.time.LocalDate.parse(trimmedDate);
                        newExamDate = trimmedDate;
                    } catch (java.time.format.DateTimeParseException e) {
                        JOptionPane.showMessageDialog(
                                this,
                                "Invalid date format. Expected YYYY-MM-DD. Keeping current exam date.",
                                "Date Notice",
                                JOptionPane.WARNING_MESSAGE
                        );
                    }
                }
            }

            boolean updated = planner.updateSubject(selectedName, newName.trim(), newHours, newExamDate, newDifficulty);
            if (!updated) {
                JOptionPane.showMessageDialog(
                        this, "Another subject with that name already exists.");
                return;
            }

            planner.saveData();
            JOptionPane.showMessageDialog(
                    this, "Subject updated successfully!");
            viewSubjects();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this, "Please enter a valid whole number.");
        }
    }

    private void deleteSubject() {
        if (planner.getSubjects().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "No subjects available to delete.");
            return;
        }

        String[] names = planner.getSubjects().stream()
                .map(Subject::getSubjectName)
                .toArray(String[]::new);

        String selectedName = (String) JOptionPane.showInputDialog(
                this,
                "Select a subject to delete:",
                "Delete Subject",
                JOptionPane.QUESTION_MESSAGE,
                null,
                names,
                names[0]
        );

        if (selectedName == null) {
            return;
        }

        int sessionCount = planner.countSessionsForSubject(selectedName);
        String warningMessage = "Are you sure you want to delete subject '" + selectedName + "'?";
        if (sessionCount > 0) {
            warningMessage += "\n\nNote: This will also delete " + sessionCount
                    + " associated study session(s).";
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                warningMessage,
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            planner.deleteSubject(selectedName);
            planner.saveData();
            JOptionPane.showMessageDialog(
                    this, "Subject '" + selectedName + "' and its sessions have been deleted.");
            viewSubjects();
        }
    }

    private void addSession() {
        if (planner.getSubjects().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Add a subject first.");
            return;
        }

        String[] names = planner.getSubjects().stream()
                .map(Subject::getSubjectName)
                .toArray(String[]::new);

        String name = (String) JOptionPane.showInputDialog(
                this,
                "Choose a subject:",
                "Add Study Session",
                JOptionPane.QUESTION_MESSAGE,
                null,
                names,
                names[0]);

        if (name == null) {
            return;
        }

        String value = JOptionPane.showInputDialog(
                this, "Enter session duration in hours:");

        if (value == null) {
            return;
        }

        try {
            int hours = Integer.parseInt(value.trim());

            if (hours <= 0) {
                JOptionPane.showMessageDialog(
                        this, "Duration must be positive.");
                return;
            }

            planner.addSession(name, hours);
            planner.saveData();
            viewSessions();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this, "Enter a valid whole number.");
        }
    }

    private void viewSessions() {
        StringBuilder text = new StringBuilder("STUDY SESSIONS\n\n");

        if (planner.getSessions().isEmpty()) {
            text.append("No sessions added yet.");
        }

        int number = 1;

        for (StudySession s : planner.getSessions()) {
            text.append("Session ").append(number++)
                    .append("\nSubject: ")
                    .append(s.getSubjectName())
                    .append("\nDuration: ")
                    .append(s.getDuration()).append(" hour(s)")
                    .append("\nStatus: ")
                    .append(s.isCompleted()
                            ? "Completed" : "Pending")
                    .append("\n----------------------\n");
        }

        output.setText(text.toString());
    }

    private void completeSession() {
        if (planner.getSessions().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "There are no sessions yet.");
            return;
        }

        String value = JOptionPane.showInputDialog(
                this, "Enter session number to complete:");

        if (value == null) {
            return;
        }

        try {
            int number = Integer.parseInt(value.trim());
            planner.completeSession(number);
            planner.saveData();
            viewSessions();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this, "Enter a valid session number.");
        }
    }

    private void showSummary() {
        int totalHours = 0;
        int completed = 0;

        for (Subject s : planner.getSubjects()) {
            totalHours += s.getStudyHours();
        }

        for (StudySession s : planner.getSessions()) {
            if (s.isCompleted()) {
                completed++;
            }
        }

        int total = planner.getSessions().size();
        double progress = total == 0
                ? 0 : completed * 100.0 / total;

        progressBar.setValue((int) Math.round(progress));
        progressBar.setString(String.format("Overall Completion: %.1f%%", progress));
        progressBar.setVisible(true);

        output.setText(
                "STUDY PROGRESS\n\n"
                        + "Total subjects: "
                        + planner.getSubjects().size()
                        + "\nPlanned study hours: " + totalHours
                        + "\nTotal sessions: " + total
                        + "\nCompleted sessions: " + completed
                        + "\nPending sessions: " + (total - completed)
                        + String.format(
                        "\nCompletion: %.2f%%", progress));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PlannerGUI gui = new PlannerGUI();
            gui.setVisible(true);
        });
    }

    private void showDashboard() {
        progressBar.setVisible(false);
        int plannedHours = 0;
        int completed = 0;

        for (Subject s : planner.getSubjects()) {
            plannedHours += s.getStudyHours();
        }

        for (StudySession s : planner.getSessions()) {
            if (s.isCompleted()) {
                completed++;
            }
        }

        int total = planner.getSessions().size();
        int pending = total - completed;

        double percentage = total == 0
                ? 0 : completed * 100.0 / total;

        // Modern Overview Progress Banner
        JPanel banner = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(PANEL_COLOR);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.setColor(new Color(65, 55, 95));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.dispose();
            }
        };
        banner.setOpaque(false);
        banner.setLayout(new BorderLayout(8, 8));
        banner.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JPanel bannerHeader = new JPanel(new BorderLayout());
        bannerHeader.setOpaque(false);

        JLabel bannerTitle = new JLabel("STUDY OVERVIEW");
        bannerTitle.setFont(new Font("Arial", Font.BOLD, 12));
        bannerTitle.setForeground(MUTED_COLOR);

        JLabel bannerPercent = new JLabel(String.format("Completion: %.1f%%", percentage));
        bannerPercent.setFont(new Font("Arial", Font.BOLD, 13));
        bannerPercent.setForeground(new Color(196, 181, 253));

        bannerHeader.add(bannerTitle, BorderLayout.WEST);
        bannerHeader.add(bannerPercent, BorderLayout.EAST);

        JProgressBar dashBar = new JProgressBar(0, 100);
        dashBar.setValue((int) Math.round(percentage));
        dashBar.setStringPainted(true);
        dashBar.setString(String.format("%.1f%% Completed", percentage));
        dashBar.setFont(new Font("Arial", Font.BOLD, 11));
        dashBar.setForeground(new Color(147, 128, 224));
        dashBar.setBackground(new Color(24, 32, 45));
        dashBar.setBorderPainted(false);
        dashBar.setPreferredSize(new Dimension(dashBar.getPreferredSize().width, 18));

        JLabel motivational = new JLabel("Keep going! Every study session counts.");
        motivational.setFont(new Font("Arial", Font.ITALIC, 11));
        motivational.setForeground(new Color(148, 163, 184));

        banner.add(bannerHeader, BorderLayout.NORTH);
        banner.add(dashBar, BorderLayout.CENTER);
        banner.add(motivational, BorderLayout.SOUTH);

        // 2x2 Metric Cards Grid
        JPanel grid = new JPanel(new GridLayout(2, 2, 12, 12));
        grid.setBackground(BG_COLOR);
        grid.setOpaque(true);

        grid.add(createCard("TOTAL SUBJECTS",
                String.valueOf(planner.getSubjects().size()),
                "Active registered courses"));

        grid.add(createCard("PLANNED HOURS",
                String.valueOf(plannedHours),
                "Target study commitment"));

        grid.add(createCard("COMPLETED SESSIONS",
                String.valueOf(completed),
                "Finished study sessions"));

        grid.add(createCard("PENDING SESSIONS",
                String.valueOf(pending),
                "Remaining study sessions"));

        // Upcoming Exams Panel
        JPanel examsPanel = createExamsPanel(planner.getUpcomingExamsSorted());

        // Overall Dashboard Container
        JPanel dashboard = new JPanel();
        dashboard.setLayout(new BoxLayout(dashboard, BoxLayout.Y_AXIS));
        dashboard.setBackground(BG_COLOR);
        dashboard.setBorder(BorderFactory.createEmptyBorder(12, 16, 16, 16));

        banner.setAlignmentX(Component.LEFT_ALIGNMENT);
        grid.setAlignmentX(Component.LEFT_ALIGNMENT);
        examsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        dashboard.add(banner);
        dashboard.add(Box.createVerticalStrut(12));
        dashboard.add(grid);
        dashboard.add(Box.createVerticalStrut(14));
        dashboard.add(examsPanel);

        showOutput();
        scrollPane.setViewportView(dashboard);

        output.setText(
                "STUDY PROGRESS: "
                        + String.format("%.1f%%", percentage)
                        + "\n\nKeep going! Every study session counts."
        );
    }

    private JPanel createExamsPanel(java.util.ArrayList<Subject> exams) {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(PANEL_COLOR);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.setColor(new Color(65, 55, 95));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setLayout(new BorderLayout(0, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("UPCOMING EXAMS & PRIORITY COUNTDOWN");
        title.setFont(new Font("Arial", Font.BOLD, 12));
        title.setForeground(MUTED_COLOR);

        JLabel sub = new JLabel("Sorted by date");
        sub.setFont(new Font("Arial", Font.ITALIC, 11));
        sub.setForeground(new Color(148, 163, 184));

        header.add(title, BorderLayout.WEST);
        header.add(sub, BorderLayout.EAST);
        panel.add(header, BorderLayout.NORTH);

        if (exams.isEmpty()) {
            JLabel emptyLabel = new JLabel("No exam dates scheduled yet. Set exam dates when adding or editing subjects!");
            emptyLabel.setFont(new Font("Arial", Font.ITALIC, 12));
            emptyLabel.setForeground(new Color(156, 163, 175));
            emptyLabel.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));
            panel.add(emptyLabel, BorderLayout.CENTER);
        } else {
            JPanel listPanel = new JPanel();
            listPanel.setOpaque(false);
            listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

            for (Subject s : exams) {
                JPanel row = new JPanel(new BorderLayout(10, 0));
                row.setOpaque(false);
                row.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(45, 55, 75)),
                        BorderFactory.createEmptyBorder(8, 4, 8, 4)
                ));

                // Left: Subject Name & Difficulty tag
                JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
                left.setOpaque(false);

                JLabel nameLabel = new JLabel(s.getSubjectName());
                nameLabel.setFont(new Font("Arial", Font.BOLD, 13));
                nameLabel.setForeground(TEXT_COLOR);

                JLabel diffBadge = new JLabel(s.getDifficulty());
                diffBadge.setFont(new Font("Arial", Font.PLAIN, 10));
                diffBadge.setForeground(new Color(196, 181, 253));
                diffBadge.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(75, 70, 105), 1, true),
                        BorderFactory.createEmptyBorder(1, 5, 1, 5)
                ));

                left.add(nameLabel);
                left.add(diffBadge);

                // Right: Countdown & Priority badge
                JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
                right.setOpaque(false);

                JLabel countdownLabel = new JLabel(s.getExamDate() + "  —  " + s.getCountdownText());
                countdownLabel.setFont(new Font("Arial", Font.PLAIN, 12));
                countdownLabel.setForeground(new Color(209, 213, 219));

                String priority = s.getPriority();
                JLabel priorityBadge = new JLabel(priority);
                priorityBadge.setFont(new Font("Arial", Font.BOLD, 10));
                priorityBadge.setOpaque(true);

                Color priorityBg;
                if ("URGENT".equals(priority)) {
                    priorityBg = new Color(220, 38, 38);
                } else if ("HIGH".equals(priority)) {
                    priorityBg = new Color(217, 119, 6);
                } else if ("MEDIUM".equals(priority)) {
                    priorityBg = new Color(124, 58, 237);
                } else if ("PASSED".equals(priority)) {
                    priorityBg = new Color(75, 85, 99);
                    countdownLabel.setForeground(new Color(156, 163, 175));
                } else {
                    priorityBg = new Color(16, 185, 129);
                }

                priorityBadge.setBackground(priorityBg);
                priorityBadge.setForeground(Color.WHITE);
                priorityBadge.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));

                right.add(countdownLabel);
                right.add(priorityBadge);

                row.add(left, BorderLayout.WEST);
                row.add(right, BorderLayout.EAST);

                listPanel.add(row);
            }

            panel.add(listPanel, BorderLayout.CENTER);
        }

        return panel;
    }

    private JPanel createCard(String title, String value) {
        return createCard(title, value, "");
    }

    private JPanel createCard(String title, String value, String subtitle) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(PANEL_COLOR);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.setColor(new Color(65, 55, 95));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout(0, 4));
        card.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 11));
        titleLabel.setForeground(MUTED_COLOR);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 28));
        valueLabel.setForeground(new Color(196, 181, 253));

        JLabel subLabel = new JLabel(subtitle);
        subLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        subLabel.setForeground(new Color(148, 163, 184));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        card.add(subLabel, BorderLayout.SOUTH);

        return card;
    }

    private void setDailyTarget() {
        String value = JOptionPane.showInputDialog(
                this,
                "Enter your daily study target in hours:",
                planner.getDailyTarget()
        );

        if (value == null) {
            return;
        }

        try {
            int hours = Integer.parseInt(value.trim());

            if (hours <= 0) {
                JOptionPane.showMessageDialog(
                        this, "Target must be greater than zero."
                );
                return;
            }

            planner.setDailyTarget(hours);
            planner.saveData();

            JOptionPane.showMessageDialog(
                    this, "Daily target updated to " + hours + " hours."
            );

            showDailyTarget();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this, "Please enter a valid whole number."
            );
        }
    }
    private void showDailyTarget() {
        int completedHours = 0;

        for (StudySession session : planner.getSessions()) {
            if (session.isCompleted()) {
                completedHours += session.getDuration();
            }
        }

        int target = planner.getDailyTarget();
        int remaining = Math.max(0, target - completedHours);
        int progress = (int) Math.min(
                100,
                completedHours * 100.0 / target
        );

        progressBar.setValue(progress);

        output.setText(
                "DAILY STUDY TARGET\n\n"
                        + "Target: " + target + " hours\n"
                        + "Completed hours: " + completedHours + "\n"
                        + "Remaining hours: " + remaining + "\n"
                        + "Progress: " + progress + "%"
        );
    }


    private void showSubjectProgress() {
        JPanel progressPanel = new JPanel();
        progressPanel.setBackground(BG_COLOR);
        progressPanel.setOpaque(true);
        progressPanel.setLayout(new BoxLayout(
                progressPanel, BoxLayout.Y_AXIS
        ));
        progressPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );
        progressPanel.setBackground(BG_COLOR);

        if (planner.getSubjects().isEmpty()) {
            output.setVisible(true);
            output.setText("No subjects added yet.");
            progressBar.setValue(0);
            return;
        }

        for (Subject subject : planner.getSubjects()) {
            String subjectName = subject.getSubjectName();
            int targetHours = subject.getStudyHours();
            int completedHours = 0;

            for (StudySession session : planner.getSessions()) {
                if (session.isCompleted()
                        && session.getSubjectName()
                        .equalsIgnoreCase(subjectName)) {
                    completedHours += session.getDuration();
                }
            }

            int percentage = targetHours > 0
                    ? (int) Math.min(
                    100,
                    completedHours * 100.0 / targetHours
            )
                    : 0;

            JLabel nameLabel = new JLabel(
                    subjectName + " — " + completedHours
                            + " / " + targetHours + " hours"
            );
            nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
            nameLabel.setForeground(TEXT_COLOR);
            nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

            JProgressBar subjectBar = new JProgressBar(0, 100);
            subjectBar.setBackground(PANEL_COLOR);
            subjectBar.setForeground(new Color(139, 126, 200));
            subjectBar.setStringPainted(true);
            subjectBar.setValue(percentage);
            subjectBar.setStringPainted(true);
            subjectBar.setString(percentage + "%");
            subjectBar.setAlignmentX(Component.LEFT_ALIGNMENT);
            subjectBar.setMaximumSize(
                    new Dimension(Integer.MAX_VALUE, 22)
            );

            progressPanel.add(nameLabel);
            progressPanel.add(Box.createVerticalStrut(5));
            progressPanel.add(subjectBar);
            progressPanel.add(Box.createVerticalStrut(18));
        }

        JScrollPane subjectScrollPane = new JScrollPane(progressPanel);
        subjectScrollPane.getViewport().setBackground(BG_COLOR);
        subjectScrollPane.setBackground(BG_COLOR);
        subjectScrollPane.setBorder(null);

        // Replace the current center component.

        scrollPane.setViewportView(progressPanel);
        output.setVisible(true);

        revalidate();
        repaint();


        output.setVisible(false);

        revalidate();
        repaint();
    }

    private void showOutput() {
        scrollPane.setViewportView(output);
        output.setVisible(true);

        revalidate();
        repaint();
    }

    private void showFocusMode() {
        if (focusPanel == null) {
            initFocusPanel();
        } else {
            refreshFocusSubjectDropdown();
        }
        scrollPane.setViewportView(focusPanel);
        revalidate();
        repaint();
    }

    private void initFocusPanel() {
        pomodoroTimer = new javax.swing.Timer(1000, e -> handleTimerTick());

        focusPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(PANEL_COLOR);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.setColor(new Color(65, 55, 95));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 14, 14);
                g2.dispose();
            }
        };
        focusPanel.setOpaque(false);
        focusPanel.setLayout(new BoxLayout(focusPanel, BoxLayout.Y_AXIS));
        focusPanel.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JLabel titleLabel = new JLabel("POMODORO FOCUS MODE");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subLabel = new JLabel("25 minutes of deep focus followed by a 5-minute break.");
        subLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        subLabel.setForeground(new Color(156, 163, 175));
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        timerModeLabel = new JLabel("FOCUS SESSION: SELECT SUBJECT");
        timerModeLabel.setFont(new Font("Arial", Font.BOLD, 12));
        timerModeLabel.setForeground(new Color(196, 181, 253));
        timerModeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subject selector row
        JPanel subjectRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        subjectRow.setOpaque(false);

        JLabel chooseLabel = new JLabel("Target Subject:");
        chooseLabel.setFont(new Font("Arial", Font.BOLD, 13));
        chooseLabel.setForeground(TEXT_COLOR);

        focusSubjectCombo = new JComboBox<>();
        focusSubjectCombo.setFont(new Font("Arial", Font.PLAIN, 13));
        focusSubjectCombo.setPreferredSize(new Dimension(200, 28));
        refreshFocusSubjectDropdown();

        subjectRow.add(chooseLabel);
        subjectRow.add(focusSubjectCombo);
        subjectRow.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Huge Countdown Display
        timerDisplayLabel = new JLabel("25:00");
        timerDisplayLabel.setFont(new Font("Monospaced", Font.BOLD, 56));
        timerDisplayLabel.setForeground(new Color(196, 181, 253));
        timerDisplayLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Progress Bar
        timerProgressBar = new JProgressBar(0, 100);
        timerProgressBar.setValue(0);
        timerProgressBar.setStringPainted(true);
        timerProgressBar.setString("0%");
        timerProgressBar.setFont(new Font("Arial", Font.BOLD, 11));
        timerProgressBar.setForeground(new Color(139, 126, 200));
        timerProgressBar.setBackground(new Color(24, 32, 45));
        timerProgressBar.setBorderPainted(false);
        timerProgressBar.setMaximumSize(new Dimension(420, 20));
        timerProgressBar.setPreferredSize(new Dimension(380, 20));
        timerProgressBar.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Control Buttons
        JPanel controlsRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        controlsRow.setOpaque(false);

        startResumeBtn = new JButton("Start");
        pauseBtn = new JButton("Pause");
        stopResetBtn = new JButton("Stop / Reset");

        styleButton(startResumeBtn);
        styleButton(pauseBtn);
        styleButton(stopResetBtn);

        pauseBtn.setEnabled(false);

        startResumeBtn.addActionListener(e -> startOrResumeTimer());
        pauseBtn.addActionListener(e -> pauseTimer());
        stopResetBtn.addActionListener(e -> stopAndResetTimer());

        controlsRow.add(startResumeBtn);
        controlsRow.add(pauseBtn);
        controlsRow.add(stopResetBtn);
        controlsRow.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add components to panel
        focusPanel.add(titleLabel);
        focusPanel.add(Box.createVerticalStrut(4));
        focusPanel.add(subLabel);
        focusPanel.add(Box.createVerticalStrut(16));
        focusPanel.add(subjectRow);
        focusPanel.add(Box.createVerticalStrut(18));
        focusPanel.add(timerModeLabel);
        focusPanel.add(Box.createVerticalStrut(6));
        focusPanel.add(timerDisplayLabel);
        focusPanel.add(Box.createVerticalStrut(12));
        focusPanel.add(timerProgressBar);
        focusPanel.add(Box.createVerticalStrut(20));
        focusPanel.add(controlsRow);
    }

    private void startOrResumeTimer() {
        if (planner.getSubjects().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please add a subject first before starting Focus Mode.",
                    "No Subjects Found",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (focusSubjectCombo.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a subject to study.",
                    "Select Subject",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        selectedFocusSubject = (String) focusSubjectCombo.getSelectedItem();
        isTimerRunning = true;
        pomodoroTimer.start();
        updateControlButtons();
        updateTimerUI();
    }

    private void pauseTimer() {
        if (isTimerRunning && pomodoroTimer != null) {
            pomodoroTimer.stop();
            isTimerRunning = false;
            updateControlButtons();
            updateTimerUI();
        }
    }

    private void stopAndResetTimer() {
        if (pomodoroTimer != null) {
            pomodoroTimer.stop();
        }
        isTimerRunning = false;
        isBreakMode = false;
        timeRemainingSeconds = FOCUS_TIME_SECONDS;
        updateControlButtons();
        updateTimerUI();
    }

    private void handleTimerTick() {
        if (timeRemainingSeconds > 0) {
            timeRemainingSeconds--;
            updateTimerUI();

            if (timeRemainingSeconds == 0) {
                pomodoroTimer.stop();
                isTimerRunning = false;

                if (!isBreakMode) {
                    // Record completed focus session (1 hour credit)
                    planner.recordCompletedFocusSession(selectedFocusSubject, 1);
                    planner.saveData();

                    JOptionPane.showMessageDialog(
                            this,
                            "Focus session completed! 1 hour has been recorded for " + selectedFocusSubject
                                    + ".\nGreat job! Starting your 5-minute break now.",
                            "Focus Complete",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    // Switch to 5-minute break
                    isBreakMode = true;
                    timeRemainingSeconds = BREAK_TIME_SECONDS;
                    updateTimerUI();
                    isTimerRunning = true;
                    pomodoroTimer.start();
                    updateControlButtons();
                } else {
                    // Break finished
                    JOptionPane.showMessageDialog(
                            this,
                            "Break over! Ready for your next focus session?",
                            "Break Complete",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    isBreakMode = false;
                    timeRemainingSeconds = FOCUS_TIME_SECONDS;
                    updateTimerUI();
                    updateControlButtons();
                }
            }
        }
    }

    private void updateTimerUI() {
        if (timerDisplayLabel == null) return;

        int minutes = timeRemainingSeconds / 60;
        int seconds = timeRemainingSeconds % 60;
        timerDisplayLabel.setText(String.format("%02d:%02d", minutes, seconds));

        int totalSeconds = isBreakMode ? BREAK_TIME_SECONDS : FOCUS_TIME_SECONDS;
        int elapsedSeconds = totalSeconds - timeRemainingSeconds;
        int progress = (int) Math.round((elapsedSeconds * 100.0) / totalSeconds);

        timerProgressBar.setValue(progress);
        timerProgressBar.setString(progress + "%");

        if (isBreakMode) {
            timerModeLabel.setText("BREAK TIME — RELAX & RECHARGE");
            timerModeLabel.setForeground(new Color(52, 211, 153));
            timerDisplayLabel.setForeground(new Color(52, 211, 153));
            timerProgressBar.setForeground(new Color(52, 211, 153));
        } else {
            String subjectText = selectedFocusSubject.isEmpty() ? "READY" : selectedFocusSubject.toUpperCase();
            timerModeLabel.setText("FOCUS SESSION: " + subjectText);
            timerModeLabel.setForeground(new Color(196, 181, 253));
            timerDisplayLabel.setForeground(new Color(196, 181, 253));
            timerProgressBar.setForeground(new Color(139, 126, 200));
        }
    }

    private void updateControlButtons() {
        if (startResumeBtn == null) return;

        if (isTimerRunning) {
            startResumeBtn.setEnabled(false);
            pauseBtn.setEnabled(true);
            focusSubjectCombo.setEnabled(false);
        } else {
            startResumeBtn.setEnabled(true);
            pauseBtn.setEnabled(false);
            if (timeRemainingSeconds < (isBreakMode ? BREAK_TIME_SECONDS : FOCUS_TIME_SECONDS)) {
                startResumeBtn.setText("Resume");
                focusSubjectCombo.setEnabled(false);
            } else {
                startResumeBtn.setText("Start");
                focusSubjectCombo.setEnabled(true);
            }
        }
    }

    private void refreshFocusSubjectDropdown() {
        if (focusSubjectCombo == null) return;
        String prevSelected = (String) focusSubjectCombo.getSelectedItem();
        focusSubjectCombo.removeAllItems();
        for (Subject s : planner.getSubjects()) {
            focusSubjectCombo.addItem(s.getSubjectName());
        }
        if (prevSelected != null && planner.getSubject(prevSelected) != null) {
            focusSubjectCombo.setSelectedItem(prevSelected);
        }
    }

}

