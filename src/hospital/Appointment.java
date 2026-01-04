package hospital;

public class Appointment {
	/**
	 * Represents an appointment between a patient and a doctor.
	 */

	    private String appointmentID;
	    private String appointmentDate;
	    private String appointmentTime;
	    private Patient patient;
	    private Doctor doctor;

	    public Appointment(String appointmentID, String appointmentDate, String appointmentTime,Patient patient, Doctor doctor) {
	        this.appointmentID = appointmentID;
	        this.appointmentDate = appointmentDate;
	        this.appointmentTime = appointmentTime;
	        this.patient = patient;
	        this.doctor = doctor;
	    }

	    /**
	     * Reschedule the appointment.
	     */
	    public void rescheduleAppointment(String newDate, String newTime) {
	        this.appointmentDate = newDate;
	        this.appointmentTime = newTime;
	    }

	    /**
	     * Cancel the appointment.
	     */
	    public void cancelAppointment() {
	        System.out.println("Appointment " + appointmentID + " has been cancelled.");
	    }

	    /**
	     * Display appointment details.
	     */
	    public void viewAppointmentDetails() {
	        System.out.println("Appointment ID: " + appointmentID);
	        System.out.println("Date: " + appointmentDate);
	        System.out.println("Time: " + appointmentTime);
	        System.out.println("Patient: " + patient.name);
	        System.out.println("Doctor: " + doctor.name);
	    }
}
