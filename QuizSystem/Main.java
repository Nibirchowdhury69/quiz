import java.awt.*;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            String[] options = {"Admin", "Student"};
            int choice = JOptionPane.showOptionDialog(null,
                    "Choose your panel",
                    "Quiz System Login",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]);

            if (choice == 0) {
                showLoginForm("Admin");
            } else if (choice == 1) {
                showLoginForm("Student");
            }
        });
    }

    private static void showLoginForm(String role) {
        JFrame frame = new JFrame(role + " Login");
        frame.setSize(350, 220);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        // Title
        JLabel title = new JLabel(role + " Login", JLabel.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        frame.add(title, BorderLayout.NORTH);

        // Form panel
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel userLabel = new JLabel("Username:");
        JLabel passLabel = new JLabel("Password:");
        JTextField userField = new JTextField(15);
        JPasswordField passField = new JPasswordField(15);

        gbc.gridx = 0; gbc.gridy = 0; form.add(userLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0; form.add(userField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; form.add(passLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1; form.add(passField, gbc);

        frame.add(form, BorderLayout.CENTER);

        // Buttons
        JPanel buttons = new JPanel();
        JButton loginBtn = new JButton("Login");
        loginBtn.setFocusPainted(false);
        buttons.add(loginBtn);
        frame.add(buttons, BorderLayout.SOUTH);

        loginBtn.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (role.equals("Admin")) {
                if (username.equals("admin") && password.equals("1234")) {
                    frame.dispose();
                    new AdminPanel().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid Admin credentials");
                }
            } else {
                if (!username.trim().isEmpty() && password.equals("4321")) {
                    frame.dispose();
                    new StudentPanel().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid Student credentials");
                }
            }
        });

        frame.setVisible(true);
    }
}
