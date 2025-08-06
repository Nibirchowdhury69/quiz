import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import javax.swing.*;

public class StudentPanel extends JFrame {
    ArrayList<Question> questionList = new ArrayList<>();
    int current = 0, score = 0;

    JLabel qLabel;
    JRadioButton aBtn, bBtn, cBtn, dBtn;
    ButtonGroup group;

    public StudentPanel() {
        setTitle("Student Quiz Panel");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        loadQuestions();

        qLabel = new JLabel();
        qLabel.setFont(new Font("Arial", Font.BOLD, 16));

        aBtn = new JRadioButton();
        bBtn = new JRadioButton();
        cBtn = new JRadioButton();
        dBtn = new JRadioButton();

        Font optionFont = new Font("SansSerif", Font.PLAIN, 14);
        aBtn.setFont(optionFont);
        bBtn.setFont(optionFont);
        cBtn.setFont(optionFont);
        dBtn.setFont(optionFont);

        group = new ButtonGroup();
        group.add(aBtn); group.add(bBtn); group.add(cBtn); group.add(dBtn);

        JButton nextBtn = new JButton("Next");
        nextBtn.setPreferredSize(new Dimension(100, 40));
        nextBtn.setFocusPainted(false);
        nextBtn.addActionListener(e -> nextQuestion());

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        panel.add(qLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(aBtn);
        panel.add(bBtn);
        panel.add(cBtn);
        panel.add(dBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(nextBtn);

        add(panel);
        showQuestion(current);
    }

    private void showQuestion(int index) {
        if (index < questionList.size()) {
            Question q = questionList.get(index);
            qLabel.setText("Q" + (index + 1) + ": " + q.question);
            aBtn.setText("A. " + q.optionA);
            bBtn.setText("B. " + q.optionB);
            cBtn.setText("C. " + q.optionC);
            dBtn.setText("D. " + q.optionD);
            group.clearSelection();
        }
    }

    private void nextQuestion() {
        if (current < questionList.size()) {
            Question q = questionList.get(current);
            String selected = null;
            if (aBtn.isSelected()) selected = "A";
            if (bBtn.isSelected()) selected = "B";
            if (cBtn.isSelected()) selected = "C";
            if (dBtn.isSelected()) selected = "D";

            if (selected != null && selected.equalsIgnoreCase(q.correctAnswer)) {
                score++;
            }
            current++;
            if (current == questionList.size()) {
                JOptionPane.showMessageDialog(this, "Quiz Complete! Your score: " + score + "/" + questionList.size());
                System.exit(0);
            } else {
                showQuestion(current);
            }
        }
    }

    @SuppressWarnings("unchecked")
    private void loadQuestions() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("questions.txt"))) {
            questionList = (ArrayList<Question>) ois.readObject();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No questions found. Please contact admin.");
            System.exit(0);
        }
    }
}
