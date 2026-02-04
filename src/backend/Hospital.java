package backend;

import java.util.ArrayList;

public class Hospital {
    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Doctor> doctors = new ArrayList<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();

    //  Add entities
    public void addPatient(Patient p) {
        patients.add(p);
    }

    public void addDoctor(Doctor d) {
        doctors.add(d);
    }

    public void bookAppointment(Patient p, Doctor d, String date) {
        appointments.add(new Appointment(p, d, date));
    }

    //  Get lists
    public ArrayList<Patient> getPatients() {
        return patients;
    }

    public ArrayList<Doctor> getDoctors() {
        return doctors;
    }

    public ArrayList<Appointment> getAppointments() {
        return appointments;
    }

    //  Methods required by GUI

    // Search patient by ID
    public Patient searchPatientByID(String id) {
        if (id == null) return null; // safety check
        for (Patient p : patients) {
            if (id.equals(p.getPatientID())) {  // Corrected getter
                return p;
            }
        }
        return null;
    }

    // Search patient by Name
    public Patient searchPatientByName(String name) {
        if (name == null) return null; // safety check
        for (Patient p : patients) {
            if (name.equalsIgnoreCase(p.getName())) {
                return p;
            }
        }
        return null;
    }

    // Delete patient by ID
    public boolean deletePatient(String id) {
        Patient p = searchPatientByID(id);
        if (p != null) {
            patients.remove(p);
            return true;
        }
        return false;
    }
}
