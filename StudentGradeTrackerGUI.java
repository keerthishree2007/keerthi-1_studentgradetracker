import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentGradeTrackerGUI extends JFrame implements ActionListener {

    JLabel lblName, lblGrade;
    JTextField txtName, txtGrade;
    JButton btnAdd, btnSummary, btnClear;
    JTextArea displayArea;

    ArrayList<String> names = new ArrayList<>();
    ArrayList<Double> grades = new ArrayList<>();

    public StudentGradeTrackerGUI() {
        setTitle("Student Grade Tracker");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        lblName = new JLabel("Student Name:");
        txtName = new JTextField(20);

        lblGrade = new JLabel("Grade:");
        txtGrade = new JTextField(10);

        btnAdd = new JButton("Add Student");
        btnSummary = new JButton("Show Summary");
        btnClear = new JButton("Clear");

        displayArea = new JTextArea(18, 40);
        displayArea.setEditable(false);

        add(lblName);
        add(txtName);
        add(lblGrade);
        add(txtGrade);
        add(btnAdd);
        add(btnSummary);
        add(btnClear);
        add(new JScrollPane(displayArea));

        btnAdd.addActionListener(this);
        btnSummary.addActionListener(this);
        btnClear.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnAdd) {
            try {
                String name = txtName.getText();
                double grade = Double.parseDouble(txtGrade.getText());

                names.add(name);
                grades.add(grade);

                displayArea.append(name + " : " + grade + "\n");

                txtName.setText("");
                txtGrade.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid grade.");
            }
        }

        if (e.getSource() == btnSummary) {

            if (grades.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No student data available.");
                return;
            }

            double total = 0;
            double highest = grades.get(0);
            double lowest = grades.get(0);

            for (double grade : grades) {
                total += grade;

                if (grade > highest)
                    highest = grade;

                if (grade < lowest)
                    lowest = grade;
            }

            double average = total / grades.size();

            displayArea.append("\n==============================\n");
            displayArea.append("Total Students : " + names.size() + "\n");
            displayArea.append(String.format("Average Score : %.2f\n", average));
            displayArea.append(String.format("Highest Score : %.2f\n", highest));
            displayArea.append(String.format("Lowest Score  : %.2f\n", lowest));
            displayArea.append("==============================\n");
        }

        if (e.getSource() == btnClear) {
            names.clear();
            grades.clear();
            displayArea.setText("");
        }
    }

    public static void main(String[] args) {
        new StudentGradeTrackerGUI();
    }
}