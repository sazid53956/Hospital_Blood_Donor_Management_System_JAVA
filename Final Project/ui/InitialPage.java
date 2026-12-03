package ui;

import main.HospitalBloodDonorSystem;

import javax.swing.*;
import java.awt.*;

public class InitialPage extends JPanel {
    public InitialPage(HospitalBloodDonorSystem mainFrame) {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245));  // Light background color

        // Add image at the center (Ensure to replace path with actual image path)
        JLabel imageLabel = new JLabel(new ImageIcon("path/to/your/image.jpg"), JLabel.CENTER);
        add(imageLabel, BorderLayout.CENTER);

        // Buttons: Cancel and Next
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        JButton cancelButton = createButton("Cancel", Color.RED);
        JButton nextButton = createButton("Next", Color.GREEN);

        cancelButton.addActionListener(e -> System.exit(0));
        nextButton.addActionListener(e -> mainFrame.switchPage("loginRegister"));

        buttonPanel.add(cancelButton);
        buttonPanel.add(nextButton);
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
