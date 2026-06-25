package com.codealpha.gui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class StudentGradeTrackerGUI extends JFrame {

    JTextField nameField;
    JTextField marksField;
    JTextArea outputArea;

    ArrayList<String> names = new ArrayList<>();
    ArrayList<Double> marks = new ArrayList<>();

    public StudentGradeTrackerGUI() {

        setTitle("Student Grade Tracker");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Student Name:"));
        nameField = new JTextField(20);
        add(nameField);

        add(new JLabel("Marks:"));
        marksField = new JTextField(20);
        add(marksField);

        JButton addButton = new JButton("Add Student");
        JButton reportButton = new JButton("View Report");

        add(addButton);
        add(reportButton);

        outputArea = new JTextArea(15, 45);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea));

        addButton.addActionListener(e -> {

            String name = nameField.getText();

            if (name.isEmpty() || marksField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Enter Name and Marks");
                return;
            }

            double mark = Double.parseDouble(marksField.getText());

            names.add(name);
            marks.add(mark);

            outputArea.append("Added: " + name
                    + " | Marks: " + mark + "\n");

            nameField.setText("");
            marksField.setText("");
        });

        reportButton.addActionListener(e -> {

            if (marks.isEmpty()) {
                outputArea.append("\nNo Student Data Available\n");
                return;
            }

            double total = 0;
            double highest = marks.get(0);
            double lowest = marks.get(0);

            String topper = names.get(0);

            for (int i = 0; i < marks.size(); i++) {

                total += marks.get(i);

                if (marks.get(i) > highest) {
                    highest = marks.get(i);
                    topper = names.get(i);
                }

                if (marks.get(i) < lowest) {
                    lowest = marks.get(i);
                }
            }

            double average = total / marks.size();

            outputArea.append("\n===== REPORT =====\n");
            outputArea.append("Total Students: "
                    + names.size() + "\n");
            outputArea.append("Total Marks: "
                    + total + "\n");
            outputArea.append("Average Marks: "
                    + average + "\n");
            outputArea.append("Highest Marks: "
                    + highest + "\n");
            outputArea.append("Lowest Marks: "
                    + lowest + "\n");
            outputArea.append("Topper: "
                    + topper + "\n\n");
        });

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new StudentGradeTrackerGUI());
    }
}
        