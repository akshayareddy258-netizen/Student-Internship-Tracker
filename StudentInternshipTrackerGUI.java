import javax.swing.*;
import java.awt.*;

public class StudentInternshipTrackerGUI extends JFrame {

    JTextField company, role;
    JComboBox<String> status;
    JTextArea display;

    StudentInternshipTrackerGUI() {

        setTitle("Student Internship Tracker");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
                "STUDENT INTERNSHIP TRACKER",
                SwingConstants.CENTER
        );
        heading.setFont(new Font("Arial", Font.BOLD, 22));

        // Input panel
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        company = new JTextField();
        role = new JTextField();

        status = new JComboBox<>(new String[]{
                "Applied",
                "Shortlisted",
                "Selected",
                "Rejected"
        });

        panel.add(new JLabel("Company Name:"));
        panel.add(company);

        panel.add(new JLabel("Job Role:"));
        panel.add(role);

        panel.add(new JLabel("Status:"));
        panel.add(status);

        JButton add = new JButton("Add Internship");
        JButton clear = new JButton("Clear");

        panel.add(add);
        panel.add(clear);

        // Display area
        display = new JTextArea();
        display.setEditable(false);

        add(heading, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
        add(new JScrollPane(display), BorderLayout.SOUTH);

        // Add internship
        add.addActionListener(e -> {

            if (company.getText().isEmpty() ||
                role.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields!"
                );

            } else {

                display.append(
                    "-----------------------------\n" +
                    "Company : " + company.getText() + "\n" +
                    "Role    : " + role.getText() + "\n" +
                    "Status  : " + status.getSelectedItem() + "\n"
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Internship Added Successfully!"
                );

                company.setText("");
                role.setText("");
                status.setSelectedIndex(0);
            }
        });

        // Clear fields
        clear.addActionListener(e -> {
            company.setText("");
            role.setText("");
            status.setSelectedIndex(0);
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new StudentInternshipTrackerGUI();
    }
}