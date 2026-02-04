import backend.Hospital;
import frontend.HospitalGUI;

public class Main {
    public static void main(String[] args) {
        Hospital hospital = new Hospital();
        new HospitalGUI(hospital);
    }
}
