import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import javax.swing.*;

public class AdminPanel extends JFrame {
    ArrayList<Question> questionList = new ArrayList<>();

    public AdminPanel() {
        setTitle("Admin Panel");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton addBtn = new JButton("Add Question");
        JButton viewBtn = new JButton("View All Questions");

        addBtn.setPreferredSize(new Dimension(200, 40));
        viewBtn.setPreferredSize(new Dimension(200, 40));

        addBtn.setFocusPainted(false);
        viewBtn.setFocusPainted(false);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        addBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(addBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(viewBtn);

        add(panel);

        addBtn.addActionListener(e -> addQuestion());
        viewBtn.addActionListener(e -> viewQuestions());

        loadQuestions();
    }

    private void addQuestion() {
        JTextField qField = new JTextField();
        JTextField aField = new JTextField();
        JTextField bField = new JTextField();
        JTextField cField = new JTextField();
        JTextField dField = new JTextField();
        JTextField correctField = new JTextField();

        Object[] fields = {
            "Question:", qField,
            "Option A:", aField,
            "Option B:", bField,
            "Option C:", cField,
            "Option D:", dField,
            "Correct Option (A/B/C/D):", correctField,
        };

        int result = JOptionPane.showConfirmDialog(null, fields, "Add Question", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            Question q = new Question(
                qField.getText(),
                aField.getText(),
                bField.getText(),
                cField.getText(),
                dField.getText(),
                correctField.getText().toUpperCase()
            );
            questionList.add(q);
            saveQuestions();
            JOptionPane.showMessageDialog(this, "Question added successfully!");
        }
    }

    private void viewQuestions() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < questionList.size(); i++) {
            Question q = questionList.get(i);
            sb.append(i + 1).append(". ").append(q.question).append("\n");
            sb.append("A. ").append(q.optionA).append("\n");
            sb.append("B. ").append(q.optionB).append("\n");
            sb.append("C. ").append(q.optionC).append("\n");
            sb.append("D. ").append(q.optionD).append("\n\n");
        }
        JTextArea textArea = new JTextArea(sb.toString(), 20, 40);
        textArea.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "All Questions", JOptionPane.INFORMATION_MESSAGE);
    }

    private void saveQuestions() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("questions.txt"))) {
            oos.writeObject(questionList);
        } catch (IOException e) {
            System.err.println("Error saving questions: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadQuestions() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("questions.txt"))) {
            questionList = (ArrayList<Question>) ois.readObject();
        } catch (Exception ignored) {}
    }
}
