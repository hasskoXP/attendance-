import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class AttendanceFrame extends JFrame {
    private ArrayList<Student> students = new ArrayList<>();
    private DefaultTableModel model;
    private JTable table;
    private JTextField txtRoll, txtName;
    private JLabel lblMessage;

    public AttendanceFrame() {
        setTitle("Student Attendance System");
        setSize(680, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Top Panel: Title on top-left in blue + Input fields
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 5, 15));

        JLabel lblTitle = new JLabel("Student Attendance Registration");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(0, 102, 204));
        topPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        formPanel.add(new JLabel("Roll No:"));
        txtRoll = new JTextField(10);
        formPanel.add(txtRoll);

        formPanel.add(new JLabel("Student Name:"));
        txtName = new JTextField(16);
        formPanel.add(txtName);

        JButton btnAdd = new JButton("Add Student");
        btnAdd.setBackground(new Color(0, 102, 204));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFocusPainted(false);
        formPanel.add(btnAdd);

        topPanel.add(formPanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // Center Panel: Attendance Table
        String[] columns = {"Roll No", "Student Name", "Status"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(model);
        table.setRowHeight(26);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom Panel: Action buttons + Simple red error/status label
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 12, 15));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        JButton btnPresent = new JButton("Mark Present");
        btnPresent.setBackground(new Color(40, 167, 69));
        btnPresent.setForeground(Color.WHITE);
        btnPresent.setFocusPainted(false);

        JButton btnAbsent = new JButton("Mark Absent");
        btnAbsent.setBackground(new Color(220, 53, 69));
        btnAbsent.setForeground(Color.WHITE);
        btnAbsent.setFocusPainted(false);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setFocusPainted(false);

        btnPanel.add(btnPresent);
        btnPanel.add(btnAbsent);
        btnPanel.add(btnDelete);
        bottomPanel.add(btnPanel, BorderLayout.NORTH);

        lblMessage = new JLabel(" ");
        lblMessage.setFont(new Font("Arial", Font.PLAIN, 13));
        lblMessage.setForeground(Color.RED);
        bottomPanel.add(lblMessage, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        // Sample initial data
        addStudentData("101", "Ahmed Ali");
        addStudentData("102", "Sara Omar");

        // Button Actions
        btnAdd.addActionListener(e -> addStudent());
        btnPresent.addActionListener(e -> updateStatus("Present"));
        btnAbsent.addActionListener(e -> updateStatus("Absent"));
        btnDelete.addActionListener(e -> deleteStudent());
    }

    private void addStudent() {
        String roll = txtRoll.getText().trim();
        String name = txtName.getText().trim();

        if (roll.isEmpty() || name.isEmpty()) {
            showError("Error: Please enter both Roll No and Student Name.");
            return;
        }

        for (Student s : students) {
            if (s.getRollNo().equalsIgnoreCase(roll)) {
                showError("Error: Roll No already exists.");
                return;
            }
        }

        addStudentData(roll, name);
        txtRoll.setText("");
        txtName.setText("");
        clearMessage();
    }

    private void addStudentData(String roll, String name) {
        Student s = new Student(roll, name, "Present");
        students.add(s);
        model.addRow(new Object[]{s.getRollNo(), s.getName(), s.getStatus()});
    }

    private void updateStatus(String status) {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Error: Please select a student from the table first.");
            return;
        }
        students.get(row).setStatus(status);
        model.setValueAt(status, row, 2);
        clearMessage();
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Error: Please select a student to delete.");
            return;
        }
        students.remove(row);
        model.removeRow(row);
        clearMessage();
    }

    private void showError(String msg) {
        lblMessage.setForeground(Color.RED);
        lblMessage.setText(msg);
    }

    private void clearMessage() {
        lblMessage.setText(" ");
    }
}
