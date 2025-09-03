package hospital_management;

import java.util.HashMap;

public class Data {

    HashMap<Integer, Patient> patient() {
        Patient patient1 = new Patient("Kaveri", "30/03/2005", "Navi Mumbai", "Out patient", "7738618234");
        Patient patient2 = new Patient("Chaitanya", "31/12/2003", "Navi Mumbai", "In patient", "8169324583");
        Patient patient3 = new Patient("Niranjan", "06/01/2005", "Navi Mumbai", "In patient", "7738618234");
        Patient patient4 = new Patient("Kiyansh", "21/12/2019", "Navi Mumbai", "Out patient", "7738618234");

        HashMap<Integer,Patient> patientData = new HashMap<Integer,Patient>();
        patientData.put(10001,patient1);
        patientData.put(10002,patient2);
        patientData.put(10003,patient3);
        patientData.put(10004,patient4);
        return patientData;
    }

    HashMap<Integer, Doctor> doctor(){
        Doctor doctor1 = new Doctor("Dr. Amit", "Surgeon");
        Doctor doctor2 = new Doctor("Dr. Omkar", "Cardiologist");
        Doctor doctor3 = new Doctor("Dr. Harsh", "Dentist");
        Doctor doctor4 = new Doctor("Dr. Sarvesh", "Surgeon");

        HashMap<Integer,Doctor> doctorData = new HashMap<Integer,Doctor>();
        doctorData.put(2001,doctor1);
        doctorData.put(2002,doctor2);
        doctorData.put(2003,doctor3);
        doctorData.put(2004,doctor4);
        return doctorData;
    }

    HashMap<Integer, Appointment> appointment(){
        Appointment appointment1 = new Appointment(10001,"21/12/2020","Asthama",21,30,2001);
        Appointment appointment2 = new Appointment(10002,"21/03/2019","Fever",30,21,2002);
        Appointment appointment3 = new Appointment(10003,"21/03/2021","Cold",31,21,2003);
        Appointment appointment4 = new Appointment(10004,"30/03/2020","Eye Treatment",21,31,2004);

        HashMap<Integer,Appointment> appointmentData = new HashMap<Integer,Appointment>();
        appointmentData.put(1,appointment1);
        appointmentData.put(2,appointment2);
        appointmentData.put(3,appointment3);
        appointmentData.put(4,appointment4);
        return appointmentData;
    }
}
