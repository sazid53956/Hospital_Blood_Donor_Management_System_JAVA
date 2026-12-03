package main;

import ui.*;
import models.Donor;

import javax.swing.*;
import java.awt.*;

public class HospitalBloodDonorSystem extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    // Shared data (Donor details)
    private Donor donor = new Donor();
    private String registeredUsername = null;
    private String registeredPassword = null;

    public HospitalBloodDonorSystem() {
        setTitle("Hospital Blood Donor System");
        setSize(800, 600);  // Set the window size
        setIconImage(new ImageIcon("path/to/your/icon.png").getImage());  // Add window icon
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);  // Center the window

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add the initial page
        mainPanel.add(new InitialPage(this), "initial");

        // Add the login/register page
        mainPanel.add(new LoginRegisterPage(this), "loginRegister");

        // Add the registration page
        mainPanel.add(new RegisterPage(this), "register");

        // Add the login page
        mainPanel.add(new LoginPage(this), "login");

        // Add the donor form page
        mainPanel.add(new DonorFormPage(this, donor), "donorForm");

        add(mainPanel);
        setVisible(true);
    }

    // Method to switch to a different page (card)
    public void switchPage(String pageName) {
        cardLayout.show(mainPanel, pageName);
    }

    // Methods to set/get username and password
    public void setRegisteredCredentials(String username, String password) {
        this.registeredUsername = username;
        this.registeredPassword = password;
    }

    public String getRegisteredUsername() {
        return registeredUsername;
    }

    public String getRegisteredPassword() {
        return registeredPassword;
    }

    public static void main(String[] args) {
        new HospitalBloodDonorSystem();
    }
}
