// CENG 201 Lab Project - Creativity Component (WIP)
// Snezhnaya Zapolyarny Palace - Fatui Academy Management GUI

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FatuiAcademyGUI extends JFrame {
    private UniversitySystem system;
    private JTable studentTable;
    private DefaultTableModel tableModel;

    public FatuiAcademyGUI(UniversitySystem system) {
        this.system = system;
        initWindow();
        loadStudentsIntoTable(system.getAllStudents());
    }

    // sets up main frame, title header and student table
    private void initWindow() {
        setTitle("Snezhnaya Zapolyarny Palace - Fatui Academy Management GUI");
        setSize(820, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // top banner with snezhnaya dark cryo colors
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(24, 34, 52));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));

        JLabel titleLabel = new JLabel("Snezhnaya Zapolyarny Palace - Fatui Academy");
        titleLabel.setForeground(new Color(224, 240, 255));
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));

        JLabel subLabel = new JLabel("Harbinger Roster & Course Registration System (WIP)");
        subLabel.setForeground(new Color(150, 180, 210));
        subLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(subLabel, BorderLayout.SOUTH);
        add(headerPanel, BorderLayout.NORTH);

        // center table for registered students
        String[] columns = { "ID", "Harbinger Name", "Division / Department", "GPA", "Credits" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);
        studentTable.setRowHeight(24);
        studentTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(6, 12, 12, 12));
        add(scrollPane, BorderLayout.CENTER);
    }

    // refreshes the table rows from our custom Student[] array
    private void loadStudentsIntoTable(Student[] students) {
        tableModel.setRowCount(0);
        for (int i = 0; i < students.length; i++) {
            Student s = students[i];
            Object[] row = { s.studentId, s.name, s.department, s.gpa, s.completedCredits };
            tableModel.addRow(row);
        }
    }

    // builds sample academy data for testing the window standalone
    public static UniversitySystem createSampleAcademy() {
        UniversitySystem academy = new UniversitySystem();
        academy.addStudent(new Student(101, "Il Capitano", "Combat & Vanguard Division", 3.98, 140));
        academy.addStudent(new Student(102, "Il Dottore", "Bio-Alchemy & Heresy", 3.92, 135));
        academy.addStudent(new Student(103, "Columbina", "Damselette Choir Studies", 3.85, 110));
        academy.addStudent(new Student(104, "Arlecchino", "House of the Hearth Intel", 3.88, 125));
        academy.addStudent(new Student(105, "Pulcinella", "Snezhnaya Civic Strategy", 3.74, 130));
        academy.addStudent(new Student(106, "Scaramouche", "Inazuma Puppetry & Mech", 3.45, 95));
        academy.addStudent(new Student(107, "Sandrone", "Ruin Automaton Engineering", 3.81, 118));
        academy.addStudent(new Student(108, "La Signora", "Crimson Flame Diplomacy", 3.69, 122));
        academy.addStudent(new Student(109, "Pantalone", "Northland Bank Economics", 3.95, 138));
        academy.addStudent(new Student(111, "Tartaglia", "Abyssal Combat Tactics", 3.52, 102));

        long ts = 1734400000L;
        academy.addRegistrationRequest(new RegistrationRequest(101, "FATUI-101: Delusion Mastery", ts + 10));
        academy.addRegistrationRequest(new RegistrationRequest(104, "HEARTH-104: Covert Espionage", ts + 25));
        academy.addRegistrationRequest(new RegistrationRequest(107, "MECH-210: Ruin Guard Engineering", ts + 40));
        academy.addDropRecord(new DropRecord(106, "SNEZ-305: Cryo Archon Diplomacy", ts + 90));
        return academy;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                UniversitySystem sample = createSampleAcademy();
                FatuiAcademyGUI gui = new FatuiAcademyGUI(sample);
                gui.setVisible(true);
            }
        });
    }
}
