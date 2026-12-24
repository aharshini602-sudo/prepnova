import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class Main {

    static JFrame frame;

    static final Color NAVY = new Color(12, 30, 53);
    static final Color GREEN = new Color(15, 174, 105);
    static final Color BLUE = new Color(38, 119, 245);
    static final Color PURPLE = new Color(133, 75, 215);
    static final Color ORANGE = new Color(245, 153, 35);
    static final Color BG = new Color(245, 249, 248);
    static final Color TEXT = new Color(25, 42, 65);
    static final Color MUTED = new Color(105, 122, 140);

    static String student = "Student";
    static int score = 0;
    static int questionIndex = 0;

    static final String[][] questions = {
        {"Find the next number: 2, 4, 6, 8, ?",
            "10", "12", "14", "16", "0"},
        {"What is 15% of 200?",
            "15", "20", "30", "45", "2"},
        {"Which keyword creates an object in Java?",
            "class", "new", "void", "static", "1"},
        {"Which data type stores true or false?",
            "int", "char", "String", "boolean", "3"},
        {"What is the time complexity of binary search?",
            "O(n)", "O(log n)", "O(n²)", "O(1)", "1"}
    };

    static final String[][] javaLessons = {
        {"Introduction to Java",
            "Java is a high-level, object-oriented programming language.",
            "Example:\npublic class Main {\n"
            + "    public static void main(String[] args) {\n"
            + "        System.out.println(\"Hello Java\");\n"
            + "    }\n}"},
        {"Variables and Data Types",
            "Variables store data. Common types include int, double, char, boolean and String.",
            "int age = 20;\n"
            + "double mark = 85.5;\n"
            + "char grade = 'A';\n"
            + "boolean passed = true;\n"
            + "String name = \"Student\";"},
        {"Operators and Conditions",
            "Operators perform calculations and comparisons. if-else executes code based on a condition.",
            "int mark = 80;\n"
            + "if (mark >= 50) {\n"
            + "    System.out.println(\"Pass\");\n"
            + "} else {\n"
            + "    System.out.println(\"Fail\");\n}"},
        {"Loops and Arrays",
            "Loops repeat code. An array stores multiple values of the same type.",
            "int[] numbers = {10, 20, 30};\n"
            + "for (int n : numbers) {\n"
            + "    System.out.println(n);\n}"},
        {"Object-Oriented Programming",
            "OOP includes encapsulation, inheritance, polymorphism and abstraction.",
            "class Student {\n"
            + "    String name;\n"
            + "    void study() {\n"
            + "        System.out.println(\"Studying\");\n"
            + "    }\n}"},
        {"Inheritance and Polymorphism",
            "Inheritance allows one class to inherit another class. "
            + "Polymorphism allows one interface or method name to have different behaviours.",
            "class Animal {\n"
            + "    void sound() {\n"
            + "        System.out.println(\"Sound\");\n"
            + "    }\n}\n"
            + "class Dog extends Animal { }"},
        {"Exception Handling",
            "try-catch handles exceptions so that errors can be handled gracefully.",
            "try {\n"
            + "    int result = 10 / 0;\n"
            + "} catch (ArithmeticException e) {\n"
            + "    System.out.println(\"Cannot divide by zero\");\n}"},
        {"Collections and Strings",
            "String stores text. ArrayList is a resizable collection of elements.",
            "String name = \"PrepNova\";\n"
            + "System.out.println(name.length());\n\n"
            + "java.util.ArrayList<String> list = "
            + "new java.util.ArrayList<>();\n"
            + "list.add(\"Java\");\n"
            + "System.out.println(list);"}
    };

    static final String[][][] mockQuestions = {
        {
            {"What is 25% of 200?", "25", "50", "75", "100", "1"},
            {"Next number: 3, 6, 9, ?", "10", "11", "12", "15", "2"},
            {"A dozen means how many?", "10", "12", "20", "24", "1"},
            {"Which is an even number?", "7", "9", "11", "14", "3"},
            {"What is 8 x 7?", "54", "56", "64", "48", "1"}
        },
        {
            {"Which keyword creates an object?", "class", "new", "void", "this", "1"},
            {"Which type stores true or false?", "int", "char", "boolean", "float", "2"},
            {"Java supports which concept?", "OOP", "Only POP", "Markup only", "None", "0"},
            {"Which loop runs while a condition is true?", "if", "while", "switch", "break", "1"},
            {"Which method is the usual Java entry point?",
                "start()", "run()", "main()", "init()", "2"}
        },
        {
            {"Which keyword creates an object?", "class", "new", "void", "static", "1"},
            {"What is 10 + 15?", "20", "25", "30", "35", "1"},
            {"Which type stores true or false?", "int", "char", "boolean", "String", "2"},
            {"What is the next number: 5, 10, 15, ?", "18", "20", "25", "30", "1"},
            {"Which keyword inherits a class?", "implements", "extends", "import", "package", "1"}
        },
        {
            {"Which keyword creates an object?", "class", "new", "void", "static", "1"},
            {"What is 20% of 150?", "20", "25", "30", "35", "2"},
            {"Which data type stores true or false?", "int", "char", "boolean", "float", "2"},
            {"Which keyword inherits a class?", "extends", "static", "return", "final", "0"},
            {"Which data structure follows FIFO?", "Stack", "Queue", "Tree", "Graph", "1"}
        }
    };

    static final String[] testNames = {
        "Aptitude Practice Test",
        "Java Programming Test",
        "Full Placement Mock Test",
        "Previous Year Questions"
    };

    static final String[] testDetails = {
        "5 aptitude questions",
        "5 Java questions",
        "5 mixed placement questions",
        "5 placement practice questions"
    };

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::showWelcome);
    }

    static void setup(String title) {
        if (frame != null) {
            frame.dispose();
        }

        frame = new JFrame(title + " | PrepNova");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 720);
        frame.setMinimumSize(new Dimension(850, 600));
        frame.setLocationRelativeTo(null);
    }

    static JLabel label(String text, int size, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, size));
        l.setForeground(color);
        return l;
    }

    static JLabel heading(String text, int size) {
        JLabel l = label(text, size, TEXT);
        l.setFont(new Font("SansSerif", Font.BOLD, size));
        return l;
    }

    static JButton button(String text, Color color) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 14));
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(12, 18, 12, 18));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    static void showWelcome() {
        setup("Welcome");

        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(NAVY);

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel logo = heading("🎓  PrepNova", 38);
        logo.setForeground(new Color(77, 231, 160));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = heading("Your Future, Our Mission", 28);
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = label("Student Placement Preparation Portal",
                17, new Color(210, 225, 235));
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel features = label("✦  Practise     ✦  Learn     ✦  Grow",
                16, new Color(104, 233, 170));
        features.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton start = button("Get Started  →", GREEN);
        start.setAlignmentX(Component.CENTER_ALIGNMENT);
        start.addActionListener(e -> showLogin());

        content.add(logo);
        content.add(Box.createVerticalStrut(45));
        content.add(title);
        content.add(Box.createVerticalStrut(15));
        content.add(sub);
        content.add(Box.createVerticalStrut(30));
        content.add(features);
        content.add(Box.createVerticalStrut(45));
        content.add(start);

        p.add(content);
        frame.add(p);
        frame.setVisible(true);
    }

    static void showLogin() {
        setup("Student Login");

        JPanel outer = new JPanel(new GridLayout(1, 2));
        outer.setBackground(Color.WHITE);

        JPanel form = new JPanel();
        form.setBackground(Color.WHITE);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(new EmptyBorder(85, 55, 50, 55));

        JLabel logo = heading("🎓 PrepNova", 27);
        JLabel title = heading("Student Login", 30);
        JLabel sub = label("Continue your placement journey", 14, MUTED);

        JTextField email = new JTextField();
        JPasswordField password = new JPasswordField();

        email.setMaximumSize(new Dimension(400, 42));
        password.setMaximumSize(new Dimension(400, 42));

        form.add(logo);
        form.add(Box.createVerticalStrut(45));
        form.add(title);
        form.add(Box.createVerticalStrut(10));
        form.add(sub);
        form.add(Box.createVerticalStrut(28));
        form.add(heading("Email Address", 14));
        form.add(Box.createVerticalStrut(8));
        form.add(email);
        form.add(Box.createVerticalStrut(18));
        form.add(heading("Password", 14));
        form.add(Box.createVerticalStrut(8));
        form.add(password);
        form.add(Box.createVerticalStrut(25));

        JButton login = button("Login  →", GREEN);
        login.setAlignmentX(Component.LEFT_ALIGNMENT);

        login.addActionListener(e -> {
            String enteredEmail = email.getText().trim();

            if (enteredEmail.isEmpty()
                    || password.getPassword().length == 0) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter your email and password.");
                return;
            }

            if (!enteredEmail.contains("@")
                    || enteredEmail.startsWith("@")
                    || enteredEmail.endsWith("@")) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter a valid email address.");
                return;
            }

            student = enteredEmail.substring(0,
                    enteredEmail.indexOf("@"));

            student = student.substring(0, 1).toUpperCase()
                    + student.substring(1);

            showDashboard();
        });

        form.add(login);

        JPanel art = new JPanel(new GridBagLayout());
        art.setBackground(NAVY);

        JPanel artContent = new JPanel();
        artContent.setOpaque(false);
        artContent.setLayout(new BoxLayout(artContent, BoxLayout.Y_AXIS));

        JLabel icon = heading("🚀", 65);
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel prepare = heading("Prepare Today.", 27);
        prepare.setForeground(Color.WHITE);
        prepare.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel success = heading("Succeed Tomorrow.", 25);
        success.setForeground(new Color(78, 230, 157));
        success.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel quote = label("Small steps every day lead to big results.",
                14, Color.LIGHT_GRAY);
        quote.setAlignmentX(Component.CENTER_ALIGNMENT);

        artContent.add(icon);
        artContent.add(Box.createVerticalStrut(25));
        artContent.add(prepare);
        artContent.add(Box.createVerticalStrut(10));
        artContent.add(success);
        artContent.add(Box.createVerticalStrut(35));
        artContent.add(quote);

        art.add(artContent);
        outer.add(form);
        outer.add(art);

        frame.add(outer);
        frame.setVisible(true);
    }

    static void showDashboard() {
        setup("Dashboard");

        JPanel shell = new JPanel(new BorderLayout());
        shell.setBackground(BG);
        shell.add(sidebar("Dashboard"), BorderLayout.WEST);

        JPanel page = new JPanel(new BorderLayout(0, 20));
        page.setBackground(BG);
        page.setBorder(new EmptyBorder(28, 30, 25, 30));

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        top.add(heading("Welcome back, " + student + "! 👋", 27));
        top.add(Box.createVerticalStrut(7));
        top.add(label("Keep going! Your placement journey starts here.",
                14, MUTED));

        page.add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 22));
        center.setOpaque(false);

        JPanel stats = new JPanel(new GridLayout(1, 4, 15, 0));
        stats.setOpaque(false);

        stats.add(statCard("🎯", "Total Progress", "25%", GREEN));
        stats.add(statCard("📚", "Modules", "1 / 4", BLUE));
        stats.add(statCard("🏆", "Practice Score", score + "", PURPLE));
        stats.add(statCard("⚡", "Study Streak", "Start today", ORANGE));

        JPanel cards = new JPanel(new GridLayout(2, 2, 15, 15));
        cards.setOpaque(false);

        cards.add(moduleCard("🧠", "Aptitude Practice",
                "Reasoning • Quantitative • Verbal", GREEN,
                Main::showAptitude));

        cards.add(moduleCard("💻", "Java Programming",
                "Core Java • OOP • Programs", BLUE,
                Main::showJava));

        cards.add(moduleCard("📝", "Mock Tests",
                "Practice quizzes • Score tracking", PURPLE,
                Main::showMockTests));

        cards.add(moduleCard("🤝", "Interview Preparation",
                "HR • Technical • Coding rounds", ORANGE,
                Main::showInterview));

        JPanel middle = new JPanel(new BorderLayout(0, 18));
        middle.setOpaque(false);
        middle.add(stats, BorderLayout.NORTH);
        middle.add(cards, BorderLayout.CENTER);

        center.add(middle, BorderLayout.CENTER);
        page.add(center, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.add(label("🌱  Small daily efforts build a brighter future.",
                14, GREEN), BorderLayout.WEST);

        page.add(footer, BorderLayout.SOUTH);
        shell.add(page, BorderLayout.CENTER);

        frame.add(shell);
        frame.setVisible(true);
    }

    static JPanel sidebar(String selected) {
        JPanel side = new JPanel();
        side.setPreferredSize(new Dimension(225, 0));
        side.setBackground(NAVY);
        side.setBorder(new EmptyBorder(25, 15, 20, 15));
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));

        JLabel logo = heading("🎓 PrepNova", 23);
        logo.setForeground(Color.WHITE);
        side.add(logo);
        side.add(Box.createVerticalStrut(35));

        String[] names = {
            "Dashboard",
            "Aptitude Practice",
            "Java Programming",
            "Mock Tests",
            "Interview Preparation"
        };

        String[] icons = {
            "⌂", "🧠", "💻", "📝", "🤝"
        };

        for (int i = 0; i < names.length; i++) {
            final String name = names[i];

            JButton nav = new JButton(icons[i] + "   " + name);
            nav.setHorizontalAlignment(SwingConstants.LEFT);
            nav.setMaximumSize(new Dimension(200, 43));
            nav.setFont(new Font("SansSerif", Font.BOLD, 12));
            nav.setForeground(Color.WHITE);
            nav.setBackground(name.equals(selected) ? GREEN : NAVY);
            nav.setFocusPainted(false);
            nav.setBorder(new EmptyBorder(10, 10, 10, 5));
            nav.setCursor(new Cursor(Cursor.HAND_CURSOR));

            nav.addActionListener(e -> {
                switch (name) {
                    case "Dashboard":
                        showDashboard();
                        break;
                    case "Aptitude Practice":
                        showAptitude();
                        break;
                    case "Java Programming":
                        showJava();
                        break;
                    case "Mock Tests":
                        showMockTests();
                        break;
                    case "Interview Preparation":
                        showInterview();
                        break;
                }
            });

            side.add(nav);
            side.add(Box.createVerticalStrut(8));
        }

        side.add(Box.createVerticalGlue());
        side.add(label("👤  " + student, 14, Color.WHITE));
        side.add(Box.createVerticalStrut(15));

        JButton logout = button("↪  Logout",
                new Color(42, 61, 83));
        logout.addActionListener(e -> showWelcome());
        side.add(logout);

        return side;
    }

    static JPanel statCard(String icon, String title,
                           String value, Color color) {
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setBorder(new CompoundBorder(
                new LineBorder(new Color(224, 234, 235), 1, true),
                new EmptyBorder(16, 10, 16, 10)));
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        JLabel i = heading(icon, 26);
        JLabel t = label(title, 12, MUTED);
        JLabel v = heading(value, 23);
        v.setForeground(color);

        i.setAlignmentX(Component.CENTER_ALIGNMENT);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);
        v.setAlignmentX(Component.CENTER_ALIGNMENT);

        p.add(i);
        p.add(Box.createVerticalStrut(12));
        p.add(t);
        p.add(Box.createVerticalStrut(7));
        p.add(v);

        return p;
    }

    static JPanel moduleCard(String icon, String title,
                             String desc, Color color,
                             Runnable action) {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBackground(Color.WHITE);
        p.setBorder(new CompoundBorder(
                new LineBorder(new Color(225, 234, 235), 1, true),
                new EmptyBorder(17, 18, 15, 18)));

        JLabel top = heading(icon + "  " + title, 17);
        top.setForeground(color);

        JLabel description = label(desc, 12, MUTED);
        JButton open = button("Start Now  →", color);
        open.setFont(new Font("SansSerif", Font.BOLD, 12));
        open.addActionListener(e -> action.run());

        p.add(top, BorderLayout.NORTH);
        p.add(description, BorderLayout.CENTER);
        p.add(open, BorderLayout.SOUTH);

        return p;
    }

    static JPanel pageBase(String selected, String title,
                           String subtitle) {
        setup(title);

        JPanel shell = new JPanel(new BorderLayout());
        shell.setBackground(BG);
        shell.add(sidebar(selected), BorderLayout.WEST);

        JPanel page = new JPanel(new BorderLayout(0, 22));
        page.setBackground(BG);
        page.setBorder(new EmptyBorder(30, 35, 30, 35));

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.add(heading(title, 28));
        top.add(Box.createVerticalStrut(8));
        top.add(label(subtitle, 14, MUTED));

        page.add(top, BorderLayout.NORTH);
        shell.add(page, BorderLayout.CENTER);
        frame.add(shell);

        return page;
    }

    static void showAptitude() {
        JPanel page = pageBase("Aptitude Practice",
                "🧠 Aptitude Practice",
                "Practise questions and improve your problem-solving skills.");

        score = 0;
        questionIndex = 0;

        JPanel quiz = new JPanel();
        quiz.setBackground(Color.WHITE);
        quiz.setBorder(new CompoundBorder(
                new LineBorder(new Color(225, 234, 235), 1, true),
                new EmptyBorder(25, 25, 25, 25)));
        quiz.setLayout(new BoxLayout(quiz, BoxLayout.Y_AXIS));

        JLabel progress = heading("", 14);
        JLabel question = heading("", 21);
        JLabel result = label("Choose your answer.", 14, MUTED);

        ButtonGroup group = new ButtonGroup();
        JRadioButton[] options = new JRadioButton[4];

        quiz.add(progress);
        quiz.add(Box.createVerticalStrut(12));
        quiz.add(question);
        quiz.add(Box.createVerticalStrut(20));

        for (int i = 0; i < 4; i++) {
            options[i] = new JRadioButton();
            options[i].setBackground(Color.WHITE);
            options[i].setFont(new Font("SansSerif", Font.PLAIN, 16));
            options[i].setForeground(TEXT);
            options[i].setFocusPainted(false);
            group.add(options[i]);
            quiz.add(options[i]);
            quiz.add(Box.createVerticalStrut(10));
        }

        JButton check = button("Check Answer", GREEN);
        JButton next = button("Next Question  →", BLUE);

        Runnable loadQuestion = () -> {
            progress.setText("Question " + (questionIndex + 1)
                    + " of " + questions.length);
            question.setText(questions[questionIndex][0]);

            for (int i = 0; i < 4; i++) {
                options[i].setText((char) ('A' + i) + ".  "
                        + questions[questionIndex][i + 1]);
            }

            group.clearSelection();
            result.setText("Choose your answer.");
            result.setForeground(MUTED);
            check.setEnabled(true);
        };

        check.addActionListener(e -> {
            if (group.getSelection() == null) {
                JOptionPane.showMessageDialog(frame,
                        "Choose an answer.");
                return;
            }

            int chosen = -1;
            for (int i = 0; i < 4; i++) {
                if (options[i].isSelected()) {
                    chosen = i;
                }
            }

            int correct = Integer.parseInt(
                    questions[questionIndex][5]);

            if (chosen == correct) {
                score++;
                result.setText("✓ Correct answer!");
                result.setForeground(GREEN);
            } else {
                result.setText("✗ Correct answer: "
                        + questions[questionIndex][correct + 1]);
                result.setForeground(Color.RED);
            }

            check.setEnabled(false);
        });

        next.addActionListener(e -> {
            if (check.isEnabled()) {
                JOptionPane.showMessageDialog(frame,
                        "Check your answer first.");
                return;
            }

            if (questionIndex < questions.length - 1) {
                questionIndex++;
                loadQuestion.run();
            } else {
                
double percentage = (score * 100.0) / questions.length;

String performance;

if (percentage >= 80) {
    performance = "Excellent!";
} else if (percentage >= 50) {
    performance = "Good! Keep practising.";
} else {
    performance = "Keep practising. You can improve!";
}

JOptionPane.showMessageDialog(frame,
        "APTITUDE TEST RESULTS\n\n"
        + "Total Questions: " + questions.length + "\n"
        + "Correct Answers: " + score + "\n"
        + "Wrong Answers: " + (questions.length - score) + "\n"
        + "Percentage: " + String.format("%.1f", percentage) + "%\n\n"
        + performance,
        "Quiz Results",
        JOptionPane.INFORMATION_MESSAGE);

showDashboard();

            }
        });

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setBackground(Color.WHITE);
        actions.add(check);
        actions.add(next);

        quiz.add(Box.createVerticalStrut(10));
        quiz.add(result);
        quiz.add(Box.createVerticalStrut(15));
        quiz.add(actions);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(quiz, BorderLayout.NORTH);

        page.add(wrapper, BorderLayout.CENTER);
        loadQuestion.run();
        frame.setVisible(true);
    }

    static void showJava() {
        JPanel page = pageBase("Java Programming",
                "💻 Java Programming",
                "Learn Core Java, OOP concepts, and coding fundamentals.");

        JPanel content = new JPanel();
        content.setBackground(Color.WHITE);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(25, 25, 25, 25));

        for (int i = 0; i < javaLessons.length; i++) {
            final int index = i;

            JButton b = new JButton("📘  "
                    + (i + 1) + ". " + javaLessons[i][0] + "     →");
            b.setHorizontalAlignment(SwingConstants.LEFT);
            b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
            b.setBackground(new Color(246, 250, 249));
            b.setForeground(TEXT);
            b.setFont(new Font("SansSerif", Font.PLAIN, 15));

            b.addActionListener(e -> {
                JTextArea lesson = new JTextArea(
                        javaLessons[index][1] + "\n\n"
                        + "Example:\n"
                        + javaLessons[index][2]);
                lesson.setEditable(false);
                lesson.setLineWrap(true);
                lesson.setWrapStyleWord(true);
                lesson.setFont(new Font("Monospaced", Font.PLAIN, 14));
                lesson.setBackground(Color.WHITE);
                lesson.setBorder(new EmptyBorder(12, 12, 12, 12));

                JScrollPane scroll = new JScrollPane(lesson);
                scroll.setPreferredSize(new Dimension(520, 300));

                JOptionPane.showMessageDialog(frame, scroll,
                        javaLessons[index][0],
                        JOptionPane.INFORMATION_MESSAGE);
            });

            content.add(b);
            content.add(Box.createVerticalStrut(8));
        }

        page.add(new JScrollPane(content), BorderLayout.CENTER);
        frame.setVisible(true);
    }

    static void showMockTests() {
        JPanel page = pageBase("Mock Tests", "📝 Mock Tests",
                "Choose a test to practise your placement skills.");

        JPanel list = new JPanel(new GridLayout(0, 1, 0, 14));
        list.setOpaque(false);

        for (int i = 0; i < testNames.length; i++) {
            final int index = i;

            JPanel card = new JPanel(new BorderLayout(15, 5));
            card.setBackground(Color.WHITE);
            card.setBorder(new CompoundBorder(
                    new LineBorder(new Color(225, 234, 235), 1, true),
                    new EmptyBorder(18, 20, 18, 20)));

            JPanel texts = new JPanel();
            texts.setOpaque(false);
            texts.setLayout(new BoxLayout(texts, BoxLayout.Y_AXIS));
            texts.add(heading(testNames[i], 17));
            texts.add(Box.createVerticalStrut(7));
            texts.add(label(testDetails[i], 13, MUTED));

            JButton start = button("Start Test  →", GREEN);
            start.addActionListener(e -> runMockTest(index));

            card.add(texts, BorderLayout.CENTER);
            card.add(start, BorderLayout.EAST);
            list.add(card);
        }

        page.add(list, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    static void runMockTest(int testIndex) {
        String[][] test = mockQuestions[testIndex];
        int result = 0;

        for (int i = 0; i < test.length; i++) {
            String[] q = test[i];

            String[] choices = {
                q[1], q[2], q[3], q[4]
            };

            int selected = JOptionPane.showOptionDialog(
                    frame,
                    "Question " + (i + 1) + " of " + test.length
                    + "\n\n" + q[0],
                    testNames[testIndex],
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    choices,
                    choices[0]);

            if (selected == -1) {
                JOptionPane.showMessageDialog(frame,
                        "Test cancelled. You can start again anytime.");
                return;
            }

            int correct = Integer.parseInt(q[5]);

            if (selected == correct) {
                result++;
            }
        }

        score += result;

        JOptionPane.showMessageDialog(frame,
                "Test completed!\n\n"
                + "Test: " + testNames[testIndex] + "\n"
                + "Your score: " + result + " / " + test.length,
                "Mock Test Result",
                JOptionPane.INFORMATION_MESSAGE);
    }

    static void showInterview() {
        JPanel page = pageBase(
                "Interview Preparation",
                "🤝 Interview Preparation",
                "Prepare for HR, technical, and coding interviews."
        );

        JPanel list = new JPanel(new GridLayout(0, 1, 0, 15));
        list.setOpaque(false);

        String[][][] data = {
            {
                {"Tell me about yourself.",
                 "I am an IT student interested in software development. "
                 + "I am learning Java, problem-solving, and UI/UX design."},
                {"What are your strengths?",
                 "My strengths are willingness to learn, teamwork, "
                 + "and problem-solving."},
                {"What is your weakness?",
                 "I am working to improve my communication skills "
                 + "through regular practice."},
                {"Why should we hire you?",
                 "I am eager to learn, adaptable, and ready to contribute "
                 + "my skills to the team."},
                {"What are your career goals?",
                 "I want to become a skilled software developer "
                 + "and grow professionally."},
                {"Why do you want this job?",
                 "This role matches my interests and gives me an opportunity "
                 + "to learn and contribute."},
                {"Can you work in a team?",
                 "Yes. I listen to others, share ideas, and work "
                 + "towards a common goal."},
                {"How do you handle challenges?",
                 "I understand the problem, divide it into smaller steps, "
                 + "and work towards a solution."},
                {"What motivates you?",
                 "Learning new skills and completing useful projects "
                 + "motivates me."},
                {"Do you have any questions for us?",
                 "What learning and growth opportunities are available "
                 + "for new employees?"}
            },
            {
                {"What is Java?",
                 "Java is a high-level, object-oriented programming language "
                 + "used to develop different applications."},
                {"What is a class?",
                 "A class is a blueprint used to create objects."},
                {"What is an object?",
                 "An object is an instance of a class."},
                {"What is inheritance?",
                 "Inheritance allows one class to acquire accessible "
                 + "properties and methods from another class."},
                {"What is polymorphism?",
                 "Polymorphism allows the same method name or interface "
                 + "to have different behaviours."},
                {"What is encapsulation?",
                 "Encapsulation combines data and methods in a class "
                 + "and controls access to the data."},
                {"What is abstraction?",
                 "Abstraction hides implementation details and shows "
                 + "only essential features."},
                {"What is a constructor?",
                 "A constructor initializes an object when it is created."},
                {"What is the difference between JDK and JRE?",
                 "JDK provides tools for developing Java programs. "
                 + "JRE provides the environment to run Java programs."},
                {"What is exception handling?",
                 "Exception handling manages runtime problems using "
                 + "constructs such as try, catch, and finally."}
            },
            {
                {"How do you print Hello World in Java?",
                 "System.out.println(\"Hello World\");"},
                {"How do you check whether a number is even?",
                 "if (n % 2 == 0) {\n"
                 + "    System.out.println(\"Even\");\n"
                 + "} else {\n"
                 + "    System.out.println(\"Odd\");\n"
                 + "}"},
                {"How do you find the sum of two numbers?",
                 "int sum = a + b;\n"
                 + "System.out.println(sum);"},
                {"How do you find the largest of two numbers?",
                 "int largest = (a > b) ? a : b;\n"
                 + "System.out.println(largest);"},
                {"How do you reverse a string?",
                 "String text = \"Java\";\n"
                 + "String reversed = new StringBuilder(text)"
                 + ".reverse().toString();\n"
                 + "System.out.println(reversed);\n"
                 + "// Output: avaJ"},
                {"How do you find the length of a string?",
                 "String text = \"PrepNova\";\n"
                 + "System.out.println(text.length());"},
                {"How do you print numbers from 1 to 5?",
                 "for (int i = 1; i <= 5; i++) {\n"
                 + "    System.out.println(i);\n"
                 + "}"},
                {"How do you calculate factorial?",
                 "int n = 5;\n"
                 + "int fact = 1;\n"
                 + "for (int i = 1; i <= n; i++) {\n"
                 + "    fact *= i;\n"
                 + "}\n"
                 + "System.out.println(fact);\n"
                 + "// Output: 120"},
                {"How do you find the largest element in an array?",
                 "int[] a = {10, 25, 15};\n"
                 + "int largest = a[0];\n"
                 + "for (int n : a) {\n"
                 + "    if (n > largest) largest = n;\n"
                 + "}\n"
                 + "System.out.println(largest);\n"
                 + "// Output: 25"},
                {"How do you check whether a number is positive?",
                 "if (n > 0) {\n"
                 + "    System.out.println(\"Positive\");\n"
                 + "} else if (n < 0) {\n"
                 + "    System.out.println(\"Negative\");\n"
                 + "} else {\n"
                 + "    System.out.println(\"Zero\");\n"
                 + "}"}
            }
        };

        String[] categories = {
            "👤 HR Interview",
            "💻 Technical Interview",
            "⌨ Coding Interview"
        };

        Color[] colors = {GREEN, BLUE, PURPLE};

        for (int i = 0; i < categories.length; i++) {
            final int category = i;

            JPanel card = new JPanel(new BorderLayout(10, 10));
            card.setBackground(Color.WHITE);
            card.setBorder(new CompoundBorder(
                    new LineBorder(
                            new Color(225, 234, 235), 1, true),
                    new EmptyBorder(20, 20, 20, 20)));

            JLabel name = heading(categories[i], 19);
            name.setForeground(colors[i]);

            JLabel description = label(
                    "10 questions with suggested answers",
                    13, MUTED);

            JButton open = button(
                    "View 10 Questions & Answers  →",
                    colors[i]);

            open.addActionListener(e -> {
                JPanel qaPanel = new JPanel();
                qaPanel.setLayout(
                        new BoxLayout(qaPanel, BoxLayout.Y_AXIS));
                qaPanel.setBackground(Color.WHITE);
                qaPanel.setBorder(new EmptyBorder(12, 12, 12, 12));

                for (int j = 0; j < data[category].length; j++) {
                    JLabel q = heading(
                            (j + 1) + ". " + data[category][j][0],
                            15);
                    q.setForeground(colors[category]);

                    JTextArea answer = new JTextArea(
                            "Answer: " + data[category][j][1]);
                    answer.setEditable(false);
                    answer.setLineWrap(true);
                    answer.setWrapStyleWord(true);
                    answer.setFont(
                            new Font("SansSerif", Font.PLAIN, 14));
                    answer.setBackground(Color.WHITE);
                    answer.setBorder(new EmptyBorder(8, 5, 12, 5));

                    qaPanel.add(q);
                    qaPanel.add(answer);
                    qaPanel.add(Box.createVerticalStrut(10));
                }

                JScrollPane scroll = new JScrollPane(qaPanel);
                scroll.setPreferredSize(new Dimension(650, 450));

                JOptionPane.showMessageDialog(
                        frame,
                        scroll,
                        categories[category],
                        JOptionPane.INFORMATION_MESSAGE);
            });

            JPanel textPanel = new JPanel();
            textPanel.setOpaque(false);
            textPanel.setLayout(
                    new BoxLayout(textPanel, BoxLayout.Y_AXIS));
            textPanel.add(name);
            textPanel.add(Box.createVerticalStrut(8));
            textPanel.add(description);

            card.add(textPanel, BorderLayout.CENTER);
            card.add(open, BorderLayout.EAST);
            list.add(card);
        }

        page.add(list, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}