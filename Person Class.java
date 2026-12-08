//Programmer: Javan Graber
//Date: 12/7/26
//Title: Person Class

package javanproject;

import java.util.Scanner;

public class Person {
static Scanner userinput = new Scanner(System.in);
	
	protected String firstName;
	protected String lastName;
	protected String gender;
	protected int age;
	protected double weight;
	protected String height;
	protected String ethnicGroup;
	protected String religion;
	
	//Create the constructor to initialize the person
	public Person() {
		System.out.println("Enter the first name: ");
    	firstName = userinput.nextLine();
    	
    	System.out.println("Enter the last name: ");
    	lastName = userinput.nextLine();
    	
    	System.out.println("Enter the gender: ");
    	gender = userinput.nextLine();
    	
    	System.out.println("Enter the age (as an integer): ");
    	age = userinput.nextInt();
    	userinput.nextLine();
    	
    	System.out.println("Enter the weight (in pounds): ");
    	weight = userinput.nextDouble();
    	userinput.nextLine();
    	
    	System.out.println("Enter the height (with feet and inches): ");
    	height = userinput.nextLine();
    	
    	System.out.println("Enter the ethnic group: ");
    	ethnicGroup = userinput.nextLine();
    	
    	System.out.println("Enter the religion: ");
    	religion = userinput.nextLine();
	}
	//Create the greeting method
	public void sayGreeting(String personName) {
		System.out.println("Hello, I am " + personName + "! It is great to meet you!");
	}
	//Create the prayer method
	public void sayPrayer(String personReligion) {
		System.out.println("My religion is " + personReligion + ". God, I thank you for your blessings! Please guide me and watch over me!");
	}
	//Create the nap method
	public void takeNap() {
		System.out.println("I will now take a nap. ZZZZZZZZZZZZZZZZZZZZZZZZZZZZ");
	}
	//Create the eating method
	public void eatSomething() {
		System.out.println("I will now eat something *Munch Munch Crunch*. YUM!");
	}
	//Create the retrieving name method
	public String getName(String first, String last) {
		String fullName = first + " " + last;
		return fullName;
	}
	
	//Create the setter methods
	public void setFirstName(String newFirstName) {
		firstName = newFirstName;
		System.out.println("The new first name is " + firstName);
	}
	public void setLastName(String newLastName) {
		lastName = newLastName;
		System.out.println("The new last name is " + lastName);
	}
	public void setGender(String newGender) {
		gender = newGender;
		System.out.println("The new gender is " + gender);
	}
	public void setAge(int newAge) {
		age = newAge;
		System.out.println("The new age is " + age);
	}
	public void setWeight(double newWeight) {
		weight = newWeight;
		System.out.println("The new weight is " + weight);
	}
	public void setHeight(String newHeight) {
		height = newHeight;
		System.out.println("The new height is " + height);
	}
	public void setEthnicGroup(String newEthnicGroup) {
		ethnicGroup = newEthnicGroup;
		System.out.println("The new ethnic group is " + ethnicGroup);
	}
	public void setReligion(String newReligion) {
		religion = newReligion;
		System.out.println("The new religion is " + religion);
	}
	
	//Create the method that gives the person's info
	public void getPersonInfo() {
    	System.out.println("**********************************************");
    	System.out.println("First name:    " + firstName);
    	System.out.println("Last name:     " + lastName);
    	System.out.println("Gender:        " + gender);
    	System.out.println("Age:           " + age);
    	System.out.println("Weight:        " + weight);
    	System.out.println("Height:        " + height);
    	System.out.println("Ethnic Group:  " + ethnicGroup);
    	System.out.println("Religion:      " + religion);
	}
}
