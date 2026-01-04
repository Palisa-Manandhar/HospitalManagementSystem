package hospital;

/**
 * Parent class representing a person details in hospital system
 */

public class Person {
	public String personId;
	public String name;
	public int age;
	public String gender;
	public String address;
	public String contactDetails;

/**
 * Display personal details of the person
 */
	public void viewPersonalDetails() {
        System.out.println("ID: " + personId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Address: " + address);
        System.out.println("Contact: " + contactDetails);
	}
}
