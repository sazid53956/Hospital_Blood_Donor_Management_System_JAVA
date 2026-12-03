package ui;

import main.HospitalBloodDonorSystem;

import javax.swing.*;
import java.awt.*;

public class RegisterPage extends JPanel {
    public RegisterPage(HospitalBloodDonorSystem mainFrame) {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 245, 245));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBackground(new Color(245, 245, 245));

        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();

        JLabel captchaLabel = new JLabel("What is 3 + 5?");
        JTextField captchaField = new JTextField();

        JButton registerButton = createButton("Register", Color.GREEN);
        JButton backButton = createButton("Back", Color.GRAY);

        registerButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            String captcha = captchaField.getText();

            if (captcha.equals("8")) {
                mainFrame.setRegisteredCredentials(username, password);
                JOptionPane.showMessageDialog(mainFrame, "Registration successful!");
                mainFrame.switchPage("login");
            } else {
                JOptionPane.showMessageDialog(mainFrame, "Incorrect CAPTCHA.");
            }
        });

        backButton.addActionListener(e -> mainFrame.switchPage("loginRegister"));

        formPanel.add(usernameLabel);
        formPanel.add(usernameField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);
        formPanel.add(captchaLabel);
        formPanel.add(captchaField);

        // Bottom panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.add(backButton);
        buttonPanel.add(registerButton);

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
