package hospital;

public class Patient extends Person {
	/**
	 * Child class represents a patient in hospital
	 */
		private String patientId;
		/**
		 * Books an appointment with a doctor
	     * @param appointmentID Unique appointment ID
	     * @param date Appointment date
	     * @param time Appointment time
	     * @param doctor Assigned doctor
	     * @return Appointment object
		 */

		public Appointment bookAppointment(String appointmentID, String date, String time, Doctor doctor) {
	        return new Appointment(appointmentID, date, time, this, doctor);
		}
}
