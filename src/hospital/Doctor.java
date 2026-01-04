package hospital;

public class Doctor extends Person {
	/**
	 * Represents a doctor in hospital
	 */
		private String doctorID;
		private String department;

		 /**
	     * Views patient details.
	     * @param patient Patient whose details are viewed
	     */
		public void seePatientDetails(Patient patient) {
			patient.viewPersonalDetails();
		}

		/**
	    * Prescribes treatment for a patient.
	    * @param treatmentID Treatment ID
	    * @param type Treatment type
	    * @param description Treatment description
	    * @return Treatment object
	    */

	   public Treatment prescribeTreatment(String treatmentID, String type, String description) {
	       return new Treatment(treatmentID, type, description);
	   }
}
