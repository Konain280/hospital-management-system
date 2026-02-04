package backend;

public class Patient extends Person {

    private final String patientID;
    private String disease;
    private int severity;
    private String address;
    private String city;
    private String contactNumber;
    private String diseaseCategory;

    private String admittedDate;
    private String ward;

    public Patient(String name, int age, String gender,
                   String disease, int severity,
                   String address, String city, String contactNumber,
                   String diseaseCategory,
                   String admittedDate, String ward)
    {
        super(name, age, gender);
        this.patientID = IDGenerator.generatePatientID();
        this.disease = disease;
        this.severity = severity;
        this.address = address;
        this.city = city;
        this.contactNumber = contactNumber;
        this.diseaseCategory = diseaseCategory;

        this.admittedDate = admittedDate;
        this.ward = ward;
    }
// Getter
    public String getPatientID() { return patientID; }
    public String getDisease() { return disease; }
    public int getSeverity() { return severity; }
    public String getAddress() { return address; }
    public String getCity() { return city; }
    public String getContactNumber() { return contactNumber; }
    public String getDiseaseCategory() { return diseaseCategory; }
    public String getAdmittedDate() { return admittedDate; }
    public String getWard() { return ward; }
//Setter
    public void setDisease(String disease) { this.disease = disease; }
    public void setSeverity(int severity) { this.severity = severity; }
    public void setAddress(String address) { this.address = address; }
    public void setCity(String city) { this.city = city; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    public void setDiseaseCategory(String diseaseCategory) { this.diseaseCategory = diseaseCategory; }
    public void setAdmittedDate(String admittedDate) { this.admittedDate = admittedDate; }
    public void setWard(String ward) { this.ward = ward; }

    @Override
    public String toString() {
        return "[Patient] " + patientID +
                " - " + name +
                ", Address: " + address +
                ", City: " + city +
                ", Contact: " + contactNumber +
                ", Disease Category: " + diseaseCategory +
                ", Disease: " + disease +
                ", Severity: " + severity +
                ", Admitted Date: " + admittedDate +
                ", Ward: " + ward;
    }
}
