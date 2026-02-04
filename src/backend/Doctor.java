package backend;

public class Doctor extends Person {
    private final String doctorID;
    private String specialization;

    public Doctor(String name, int age, String gender, String specialization) {
        super(name, age, gender);
        this.doctorID = IDGenerator.generateDoctorID();
        this.specialization = specialization;
    }
    //Getter
    public String getDoctorID() { return doctorID; }
    public String getSpecialization() { return specialization; }

    @Override
    public String toString() {
        return "[Doctor] " + doctorID + " - " + name + ", Specialization: " + specialization;
    }
}
