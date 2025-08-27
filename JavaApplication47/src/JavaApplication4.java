import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.*;

public class JavaApplication4 {

    static ArrayList<HashMap<String, String>> students = new ArrayList<>();

    public static void main(String[] args) {
        showMainMenu();
    }

    // ================= MAIN MENU =================
    public static void showMainMenu() {
        JFrame b = new JFrame("MAIN MENU");
        b.setSize(500, 300);
        b.setResizable(false);
        b.setLocationRelativeTo(null);
        b.getContentPane().setBackground(Color.yellow);
        b.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(7, 1, 10, 10));
        panel.setBackground(Color.white);

        JLabel L1 = new JLabel("1. Capture a new student");
        JLabel L2 = new JLabel("2. Search for a student");
        JLabel L3 = new JLabel("3. Delete a student");
        JLabel L4 = new JLabel("4. Print student report");
        JLabel L5 = new JLabel("5. Exit Application");

        JLabel L6 = new JLabel("Enter your choice (1–5):");
        JTextField t5 = new JTextField(10);
        JButton a = new JButton("Submit");

        panel.add(L1);
        panel.add(L2);
        panel.add(L3);
        panel.add(L4);
        panel.add(L5);
        panel.add(L6);
        panel.add(t5);
        panel.add(a);

        b.add(panel);

        // Menu choice action
        a.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String choice = t5.getText().trim();
                b.dispose(); // close menu before opening new window

                switch (choice) {
                    case "1":
                        showCaptureForm();
                        break;
                    case "2": {
                        String search = JOptionPane.showInputDialog(null, "Enter Student ID or Name to search:");
                        searchStudent(search);
                        showMainMenu();
                        break;
                    }
                    case "3": {
                        String search = JOptionPane.showInputDialog(null, "Enter Student ID or Name to delete:");
                        deleteStudent(search);
                        showMainMenu();
                        break;
                    }
                    case "4": {
                        printStudentReport();
                        showMainMenu();
                        break;
                    }
                    case "5":
                        System.exit(0);
                        break;
                    default: {
                        JOptionPane.showMessageDialog(null, "Invalid choice.");
                        showMainMenu();
                    }
                }
            }
        });

        b.setVisible(true);
    }

    // ================= CAPTURE STUDENT FORM =================
    public static void showCaptureForm() {
        JFrame f = new JFrame("APPLICATION FORM");
        f.setSize(500, 300);
        f.setResizable(false);
        f.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBackground(Color.white);

        JLabel L1 = new JLabel("Username:");
        JTextField t1 = new JTextField(20);

        JLabel L2 = new JLabel("Age:");
        JTextField t2 = new JTextField(20);

        JLabel L3 = new JLabel("Email:");
        JTextField t3 = new JTextField(20);

        JLabel L4 = new JLabel("Student ID:");
        JTextField t4 = new JTextField(20);

        JLabel L5 = new JLabel("Course:");
        JTextField t5 = new JTextField(20);

        JButton submitBtn = new JButton("Submit");
        
        panel.add(L1);
        panel.add(t1);
        panel.add(L2);
        panel.add(t2);
        panel.add(L3);
        panel.add(t3);
        panel.add(L4);
        panel.add(t4);
        panel.add(L5);
        panel.add(t5);
        panel.add(submitBtn);

        f.add(panel);

        // Submit button action
        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String username = t1.getText();
                    String ageText = t2.getText(); // get age input
                    String IDText = t4.getText(); // get ID input

                    int age = Integer.parseInt(ageText);
                    int ID = Integer.parseInt(IDText);
                    String email = t3.getText();
                    String course = t5.getText();

                    saveDetails(username, age, email, ID, course);

                    JOptionPane.showMessageDialog(f, "Student Saved!");

                    f.dispose(); // close form
                    showMainMenu(); // return to main menu

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Please enter valid numbers for Age and ID.");
                }
            }
        });

        f.setVisible(true);
    }

    // ================= SAVE STUDENT =================
    public static void saveDetails(String name, int age, String email, int ID, String course) {
        HashMap<String, String> student = new HashMap<>();
        student.put("STUDENT ID", String.valueOf(ID));
        student.put("STUDENT NAME", name);
        student.put("STUDENT AGE", String.valueOf(age));
        student.put("STUDENT EMAIL", email);
        student.put("STUDENT COURSE", course);

        students.add(student); // ✅ add student record
    }

    // ================= SEARCH =================
    public static void searchStudent(String search) {
        if (search == null || search.isEmpty())
            return;
        for (HashMap<String, String> student : students) {
            if (student.get("STUDENT ID").equalsIgnoreCase(search) ||
                student.get("STUDENT NAME").equalsIgnoreCase(search)) {
                JOptionPane.showMessageDialog(null, "Student Found:\n" + student.toString());
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "No student found with ID/Name: " + search);
    }

    // ================= DELETE =================
    public static void deleteStudent(String search) {
        if (search == null || search.isEmpty())
            return;
        for (int i = 0; i < students.size(); i++) {
            HashMap<String, String> student = students.get(i);
            if (student.get("STUDENT ID").equalsIgnoreCase(search) ||
                student.get("STUDENT NAME").equalsIgnoreCase(search)) {
                students.remove(i);
                JOptionPane.showMessageDialog(null, "Student deleted successfully.");
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "No student found with ID/Name: " + search);
    }

    // ================= REPORT =================
    public static void printStudentReport() {
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No student records to display.");
            return;
        }
        StringBuilder report = new StringBuilder("===== STUDENT REPORT =====\n\n");
        for (HashMap<String, String> student : students) {
            for (String key : student.keySet()) {
                report.append(key).append(": ").append(student.get(key)).append("\n");
            }
            report.append("\n");
        }
        JOptionPane.showMessageDialog(null, report.toString());
    }
}