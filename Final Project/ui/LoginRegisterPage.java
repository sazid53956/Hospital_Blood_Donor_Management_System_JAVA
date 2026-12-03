package ui;

import main.HospitalBloodDonorSystem;

import javax.swing.*;
import java.awt.*;

public class LoginRegisterPage extends JPanel {
    public LoginRegisterPage(HospitalBloodDonorSystem mainFrame) {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 245, 245));  // Light background

        // Panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.setLayout(new GridLayout(3, 1, 10, 10));

        JButton registerButton = createButton("Register", Color.BLUE);
        JButton loginButton = createButton("Login", Color.ORANGE);
        JButton backButton = createButton("Back", Color.GRAY);

        registerButton.addActionListener(e -> mainFrame.switchPage("register"));
        loginButton.addActionListener(e -> mainFrame.switchPage("login"));
        backButton.addActionListener(e -> mainFrame.switchPage("initial"));

        buttonPanel.add(registerButton);
        buttonPanel.add(loginButton);
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.CENTER);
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
