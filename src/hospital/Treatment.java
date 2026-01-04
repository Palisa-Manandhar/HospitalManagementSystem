package hospital;

public class Treatment {
	/**
	 * Represents a treatment prescribed by a doctor.
	 */
	    private String treatmentID;
	    private String type;
	    private String description;
	    
	    public Treatment(String treatmentID, String type, String description) {
	        this.treatmentID = treatmentID;
	        this.type = type;
	        this.description = description;
	    }

	    /**
	     * Update the treatment description.
	     */
	    public void updateDescription(String newDescription) {
	        this.description = newDescription;
	    }

	    /**
	     * Display treatment details.
	     */
	    public void viewTreatmentDetails() {
	        System.out.println("Treatment ID: " + treatmentID);
	        System.out.println("Type: " + type);
	        System.out.println("Description: " + description);
	    }
}
