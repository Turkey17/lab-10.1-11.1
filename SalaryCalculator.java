import javax.swing.*;
import java.awt.event.*;

public class SalaryCalculator {

    public static void main(String[] args) {
        // Create frame
        JFrame frame = new JFrame("Yearly Salary Calculator");
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Labels
        JLabel wageLabel = new JLabel("Hourly Wage:");
        wageLabel.setBounds(30, 30, 120, 25);
        frame.add(wageLabel);

        JLabel hoursLabel = new JLabel("Hours per Week:");
        hoursLabel.setBounds(30, 70, 120, 25);
        frame.add(hoursLabel);

        JLabel resultLabel = new JLabel("Yearly Salary:");
        resultLabel.setBounds(30, 150, 250, 25);
        frame.add(resultLabel);

        // Text fields
        JTextField wageField = new JTextField();
        wageField.setBounds(160, 30, 120, 25);
        frame.add(wageField);

        JTextField hoursField = new JTextField();
        hoursField.setBounds(160, 70, 120, 25);
        frame.add(hoursField);

        // Button
        JButton calculateButton = new JButton("Calculate");
        calculateButton.setBounds(100, 110, 120, 30);
        frame.add(calculateButton);

        // Button action
        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double hourlyWage = Double.parseDouble(wageField.getText());
                    double hoursPerWeek = Double.parseDouble(hoursField.getText());

                    double yearlySalary = hourlyWage * hoursPerWeek * 52;

                    resultLabel.setText("Yearly Salary: $" + yearlySalary);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers.");
                }
            }
        });

        // Show frame
        frame.setVisible(true);
    }
}