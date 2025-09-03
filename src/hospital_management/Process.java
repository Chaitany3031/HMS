package hospital_management;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Process {

    void patientDetails() {
        HashMap<Integer, Patient> patientData = new Data().patient();
        int count = 0;

        System.out.println("Enter patient ID: ");
        Scanner sc = new Scanner(System.in);
        int patientId = sc.nextInt();

        System.out.println("Patient details");
        System.out.println("-------------------------------------------------");
        for (Map.Entry<Integer, Patient> patientList : patientData.entrySet()) {
            Patient patient = patientList.getValue();
            if (patientId == patientList.getKey()) {
                System.out.println("Id: " + patientList.getKey());
                System.out.println("Name: " + patient.patientName);
                System.out.println("DOB: " + patient.patientDob);
                System.out.println("Location: " + patient.patientLocation);
                System.out.println("Phone no: " + patient.patientPhoneNo);
                System.out.println("Type: " + patient.patientType);
                count++;
            }
        }
        System.out.println("-------------------------------------------------");
        System.out.println("Total record found: " + count);
    }

    void appointmentDetails() {
        HashMap<Integer, Appointment> appointmentData = new Data().appointment();
        int count = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter patient ID: ");
        int patientId = sc.nextInt();
        SimpleDateFormat dateformat = new SimpleDateFormat("dd MMMM yyyy");
        System.out.println("Appointment details");
        System.out.println("-------------------------------------------------");
        for (Map.Entry<Integer, Appointment> appointmentList : appointmentData.entrySet()) {
            Appointment appointment = appointmentList.getValue();
            if (patientId == appointment.patientId) {
                System.out.println("patient ID: " + appointment.patientId);
                System.out.println("Date to Visit: " + dateformat.format(appointment.dateToVisit));
                System.out.println("Purpose of Visit :" + appointment.purposeOfVisit);
                count++;
            }
        }
        System.out.println("-------------------------------------------------");
        System.out.println("Total record found: " + count);
    }
}
