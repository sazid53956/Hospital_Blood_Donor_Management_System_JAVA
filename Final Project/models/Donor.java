package models;

import javax.swing.*;

public class Donor {
    private String firstName;
    private String lastName;
    private String dateOfBirth;
    private String age;
    private String bloodGroup;
    private String lastDonationDate;

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public void setLastDonationDate(String lastDonationDate) {
        this.lastDonationDate = lastDonationDate;
    }

    // Method to display donor details
    public void displayDetails() {
        String details = String.format(
                "Donor Details:\nFirst Name: %s\nLast Name: %s\nDate of Birth: %s\nAge: %s\nBlood Group: %s\nLast Donation: %s",
                firstName, lastName, dateOfBirth, age, bloodGroup, lastDonationDate
        );

        JOptionPane.showMessageDialog(null, details);
    }
}
