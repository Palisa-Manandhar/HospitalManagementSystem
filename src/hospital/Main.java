package hospital;

public class Main {
	public static void main(String[] args) {
        Patient patient = new Patient();
        patient.name = "Palisa Manandhar";
        patient.gender="Female";
        patient.personId="0224";
        patient.age=19;
        patient.address="Seoul";
        patient.contactDetails="palisamdhr@gmail.com";

        Doctor doctor = new Doctor();
        
        doctor.personId="123";
        doctor.name = "Dr. Sunita";

        Appointment appointment = patient.bookAppointment("A01", "01-01-2026", "10:00 AM", doctor);
        appointment.viewAppointmentDetails();
        doctor.seePatientDetails(patient);
    }
}
