package ui;

import main.HospitalBloodDonorSystem;
import models.Donor;

import javax.swing.*;
import java.awt.*;

public class DonorFormPage extends JPanel {
    private Donor donor;

    public DonorFormPage(HospitalBloodDonorSystem mainFrame, Donor donor) {
        this.donor = donor;

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 245, 245));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBackground(new Color(245, 245, 245));

        JLabel firstNameLabel = new JLabel("First Name:");
        JTextField firstNameField = new JTextField();

        JLabel lastNameLabel = new JLabel("Last Name:");
        JTextField lastNameField = new JTextField();

        JLabel dobLabel = new JLabel("Date of Birth:");
        JTextField dobField = new JTextField();

        JLabel ageLabel = new JLabel("Age:");
        JTextField ageField = new JTextField();

        JLabel bloodGroupLabel = new JLabel("Blood Group:");
        JTextField bloodGroupField = new JTextField();

        JLabel lastDonationLabel = new JLabel("Last Donation Date:");
        JTextField lastDonationField = new JTextField();

        JButton submitButton = createButton("Submit", Color.GREEN);
        JButton backButton = createButton("Back", Color.GRAY);

        submitButton.addActionListener(e -> {
            // Save the entered data to the Donor object
            donor.setFirstName(firstNameField.getText());
            donor.setLastName(lastNameField.getText());
            donor.setDateOfBirth(dobField.getText());
            donor.setAge(ageField.getText());
            donor.setBloodGroup(bloodGroupField.getText());
            donor.setLastDonationDate(lastDonationField.getText());

            donor.displayDetails();  // Display entered details in a dialog box
        });

        backButton.addActionListener(e -> mainFrame.switchPage("login"));

        formPanel.add(firstNameLabel);
        formPanel.add(firstNameField);
        formPanel.add(lastNameLabel);
        formPanel.add(lastNameField);
        formPanel.add(dobLabel);
        formPanel.add(dobField);
        formPanel.add(ageLabel);
        formPanel.add(ageField);
        formPanel.add(bloodGroupLabel);
        formPanel.add(bloodGroupField);
        formPanel.add(lastDonationLabel);
        formPanel.add(lastDonationField);

        // Bottom panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.add(backButton);
        buttonPanel.add(submitButton);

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
