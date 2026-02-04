package frontend;

import backend.*;
import javax.swing.*;
import java.awt.*;
import java.util.Comparator;

public class HospitalGUI extends JFrame {

    private Hospital hospital;

    //  CONSTRUCTOR
    public HospitalGUI(Hospital hospital) {
        this.hospital = hospital;
        showLoginPage();
    }

    //  LOGIN PAGE
    private void showLoginPage() {

        setTitle("Hospital Management System");
        setSize(450, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBackground(new Color(44, 62, 80));

        JLabel title = new JLabel("CITY CARE HOSPITAL", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();

        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setBackground(new Color(34, 147, 118));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 16));

        loginBtn.addActionListener(e -> showMainMenu());

        JLabel userLabel = new JLabel("Username", JLabel.CENTER);
        userLabel.setForeground(new Color(200, 200, 200)); // light grey / dark theme friendly

        JLabel passLabel = new JLabel("Password", JLabel.CENTER);
        passLabel.setForeground(new Color(200, 200, 200)); // light grey

        panel.add(title);
        panel.add(userLabel);
        panel.add(username);
        panel.add(passLabel);
        panel.add(password);
        panel.add(loginBtn);


        setContentPane(panel);
        setVisible(true);
    }

    //  MAIN MENU
    private void showMainMenu() {

        getContentPane().removeAll();
        setTitle("Hospital Dashboard");
        setSize(420, 620);
        setLocationRelativeTo(null);

        Color blue = new Color(25, 108, 196);
        Color green = new Color(46, 204, 113);
        Color orange = new Color(16, 89, 142);
        Color red = new Color(70, 115, 214);

        Font font = new Font("Arial", Font.BOLD, 20);

        JButton addPatientBtn = createButton("Add Patient", green, font, e -> addPatient());
        JButton updatePatientBtn = createButton("Update Patient", blue, font, e -> updatePatient());
        JButton searchPatientBtn = createButton("Search Patient", blue, font, e -> searchPatient());
        JButton deletePatientBtn = createButton("Delete Patient", red, font, e -> deletePatient());
        JButton showPatientsBtn = createButton("Show All Patients", orange, font, e -> showAllPatients());
        JButton addDoctorBtn = createButton("Add Doctor", green, font, e -> addDoctor());
        JButton bookAppBtn = createButton("Book Appointment", blue, font, e -> bookAppointment());
        JButton sortPatientsBtn = createButton("Sort Patients", orange, font, e -> sortPatients());

        JButton exitBtn = new JButton("Exit");
        exitBtn.setBackground(red);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFont(font);
        exitBtn.addActionListener(e -> System.exit(0));

        JPanel panel = new JPanel(new GridLayout(10, 1, 6, 6));
        panel.setBackground(Color.WHITE);

        panel.add(addPatientBtn);
        panel.add(updatePatientBtn);
        panel.add(searchPatientBtn);
        panel.add(deletePatientBtn);
        panel.add(showPatientsBtn);
        panel.add(addDoctorBtn);
        panel.add(bookAppBtn);
        panel.add(sortPatientsBtn);
        panel.add(exitBtn);

        setContentPane(panel);
        revalidate();
        repaint();
    }

    //  BUTTON MAKER
    private JButton createButton(String text, Color color, Font font, java.awt.event.ActionListener a) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(font);
        btn.setFocusPainted(false);
        btn.addActionListener(a);
        return btn;
    }

    //  FUNCTIONS

    private void addPatient() {
        try {
            String name = JOptionPane.showInputDialog(this, "Enter Name:");
            int age = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Age:"));
            String gender = JOptionPane.showInputDialog(this, "Enter Gender:");
            String disease = JOptionPane.showInputDialog(this, "Enter Disease:");
            int severity = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Severity (1-10):"));
            String address = JOptionPane.showInputDialog(this, "Enter Address:");
            String city = JOptionPane.showInputDialog(this, "Enter City:");
            String contact = JOptionPane.showInputDialog(this, "Enter Contact:");
            String diseaseCategory = JOptionPane.showInputDialog(this, "Enter Disease Category:");
            String admittedDate = JOptionPane.showInputDialog(this, "Enter Admitted Date:");
            String ward = JOptionPane.showInputDialog(this, "Enter Ward:");

            Patient p = new Patient(
                    name, age, gender, disease, severity,
                    address, city, contact, diseaseCategory,
                    admittedDate, ward
            );

            hospital.addPatient(p);
            JOptionPane.showMessageDialog(this, " Patient Added Successfully!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Invalid Input!");
        }
    }


    private void updatePatient() {

        String id = JOptionPane.showInputDialog(this, "Enter Patient ID to Update:");

        if (id == null || id.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID cannot be empty!");
            return;
        }

        Patient p = hospital.searchPatientByID(id.trim());

        if (p == null) {
            JOptionPane.showMessageDialog(this, "❌ Patient Not Found!");
            return;
        }

        // Take new values
        String newName = JOptionPane.showInputDialog(this, "Enter New Name:", p.getName());
        String newAgeStr = JOptionPane.showInputDialog(this, "Enter New Age:", p.getAge());

        try {
            int newAge = Integer.parseInt(newAgeStr.trim());

            // Update values
            p.setName(newName.trim());
            p.setAge(newAge);

            JOptionPane.showMessageDialog(this, "✅ Patient Updated Successfully!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Invalid Input!");
        }
    }


    private void searchPatient() {
        String name = JOptionPane.showInputDialog(this, "Enter Patient Name:");
        Patient p = hospital.searchPatientByName(name);

        if (p == null)
            JOptionPane.showMessageDialog(this, "Patient Not Found!");
        else
            JOptionPane.showMessageDialog(this, p.toString());
    }

    private void deletePatient() {
        String id = JOptionPane.showInputDialog(this, "Enter Patient ID:");

        if (id == null || id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID cannot be empty!");
            return;
        }

        boolean result = hospital.deletePatient(id);

        if (result)
            JOptionPane.showMessageDialog(this, " Patient Deleted Successfully!");
        else
            JOptionPane.showMessageDialog(this, " Patient Not Found!");
    }

    private void showAllPatients() {
        JOptionPane.showMessageDialog(this, hospital.getPatients().toString());
    }
    private void addDoctor() {
        try {
            String name = JOptionPane.showInputDialog(this, "Enter Doctor Name:");
            if (name == null || name.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name cannot be empty!");
                return;
            }

            String ageStr = JOptionPane.showInputDialog(this, "Enter Age:");
            if (ageStr == null || ageStr.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Age is required!");
                return;
            }
            int age;
            try {
                age = Integer.parseInt(ageStr.trim());
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for age.");
                return;
            }

            String gender = JOptionPane.showInputDialog(this, "Enter Gender:");
            if (gender == null || gender.trim().isEmpty()) gender = "Not specified";

            String specialization = JOptionPane.showInputDialog(this, "Enter Specialization:");
            if (specialization == null || specialization.trim().isEmpty()) specialization = "General";

            Doctor doctor = new Doctor(name.trim(), age, gender.trim(), specialization.trim());
            hospital.addDoctor(doctor);

            JOptionPane.showMessageDialog(this, " Doctor Added:\n" + doctor);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, " Error adding doctor. Please try again.");
        }
    }


    private void bookAppointment() {

        // Step 1: Patient ID
        String patientId = JOptionPane.showInputDialog(this, "Enter Patient ID:");

        if (patientId == null || patientId.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Patient ID required!");
            return;
        }

        Patient patient = hospital.searchPatientByID(patientId.trim());

        if (patient == null) {
            JOptionPane.showMessageDialog(this, " Patient Not Found!");
            return;
        }

        // Step 2: Doctor selection
        if (hospital.getDoctors().isEmpty()) {
            JOptionPane.showMessageDialog(this, " No doctors available!");
            return;
        }

        Doctor doctor = hospital.getDoctors().get(0); // simple selection

        // Step 3: Date
        String date = JOptionPane.showInputDialog(this, "Enter Appointment Date:");

        if (date == null || date.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Date required!");
            return;
        }

        // Step 4: Book appointment
        hospital.bookAppointment(patient, doctor, date.trim());

        JOptionPane.showMessageDialog(this,
                " Appointment Booked!\nPatient: " + patient.getName()
                        + "\nDoctor: " + doctor.getName()
                        + "\nDate: " + date);
    }


    private void sortPatients() {
        hospital.getPatients().sort(Comparator.comparing(Patient::getName));
        JOptionPane.showMessageDialog(this, "Patients Sorted!");
    }
}
