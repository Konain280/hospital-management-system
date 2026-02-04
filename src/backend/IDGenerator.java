package backend;

public class IDGenerator {


    private static int patientCounter = 100;
    private static int doctorCounter = 50;

    public static String generatePatientID() {
        return "P-" + (patientCounter++);
    }

    public static String generateDoctorID() {
        return "D-" + (doctorCounter++);
    }

}


