package hospital_management;

import java.util.Scanner;

public class App {
    void options(){
System.out.println("1.Display patient details for the patient id\n"
       +"2.Display the visiting list for the patient id\n"
       +"3.Display the list of patient by doctor id\n"
       +"4.Display all patient who are in-patient\n"
       +"5.Display only the out-patient\n"
       +"6.Display the visit details for the given date range\n"
       +"7.Display today's visited patient\n");
       System.out.println("Enter your choice: ");
       Scanner sc = new Scanner(System.in);
       int choice = sc.nextInt();
       switch (choice) {
        case 1:new Process().patientDetails();break;
        case 2:new Process().appointmentDetails();break;
        default:
            break;
       }
    }
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        App main = new App();
        main.options();
    }
}
