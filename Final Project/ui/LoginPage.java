package ui;

import main.HospitalBloodDonorSystem;

import javax.swing.*;
import java.awt.*;

public class LoginPage extends JPanel {
    public LoginPage(HospitalBloodDonorSystem mainFrame) {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 245, 245));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBackground(new Color(245, 245, 245));

        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();

        JButton loginButton = createButton("Login", Color.GREEN);
        JButton backButton = createButton("Back", Color.GRAY);

        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (username.equals(mainFrame.getRegisteredUsername()) && password.equals(mainFrame.getRegisteredPassword())) {
                mainFrame.switchPage("donorForm");
            } else {
                JOptionPane.showMessageDialog(mainFrame, "Invalid credentials.");
            }
        });

        backButton.addActionListener(e -> mainFrame.switchPage("loginRegister"));

        formPanel.add(usernameLabel);
        formPanel.add(usernameField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);

        // Bottom panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.add(backButton);
        buttonPanel.add(loginButton);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    // Utility method to create stylized buttons
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        return button;
    }
}
