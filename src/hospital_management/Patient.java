package hospital_management;

public class Patient {

    String patientName;
    String patientDob;
    String patientPhoneNo;
    String patientLocation;
    String patientType;

    public Patient(String patientName, String patientDob, String patientLocation, String patientType, String patientPhoneNo) {
        this.patientName = patientName;
        this.patientDob = patientDob;
        this.patientLocation = patientLocation;
        this.patientPhoneNo = patientPhoneNo;
        this.patientType = patientType;
    }

}
