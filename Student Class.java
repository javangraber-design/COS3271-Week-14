//Programmer: Javan Graber
//Date: 12/7/26
//Title: Student Class

package javanproject;

public class Student extends Person {
	//Create the Student class that extends the Person class

		protected String major;
		protected String classRank;
		protected String email;
		
		//Create the constructor for initialization
		public Student() {
			System.out.println("Enter the major: ");
	    	major = userinput.nextLine();
	    	
	    	System.out.println("Enter the class rank: ");
	    	classRank = userinput.nextLine();
	    	
	    	System.out.println("Enter the email: ");
	    	email = userinput.nextLine();
		}
		//Create the GoToClass method
		public void goToClass() {
			System.out.println("This is really hard work...\n");
			System.out.println("..........\n");
			System.out.println("Alright...That should be all I need to do! Wow, I sure got to learn a lot about Java!");
		}
		
		@Override
		public void eatSomething() {
			System.out.println("I'm hungry...I think I will head to the cafeteria and see what there...");
			System.out.println("*Munch Crunch*");
			System.out.println("Wow! This food is actually pretty good. Ooof, I'm pretty full now!");
		}
		
		//Create the extra setters
		public void setMajor(String newMajor) {
			major = newMajor;
			System.out.println("The new major is " + major);
		}
		public void setRank(String newRank) {
			classRank = newRank;
			System.out.println("The new class rank is " + classRank);
		}
		public void setEmail(String newEmail) {
			email = newEmail;
			System.out.println("The new email is " + email);
		}
		//Create the student display method
		public void getStudentInfo() {
	    	System.out.println("**********************************************");
	    	System.out.println("First name:    " + firstName);
	    	System.out.println("Last name:     " + lastName);
	    	System.out.println("Gender:        " + gender);
	    	System.out.println("Age:           " + age);
	    	System.out.println("Weight:        " + weight);
	    	System.out.println("Height:        " + height);
	    	System.out.println("Ethnic Group:  " + ethnicGroup);
	    	System.out.println("Religion:      " + religion);
	    	System.out.println("Major:         " + major);
	    	System.out.println("Class Rank:    " + classRank);
	    	System.out.println("Email:         " + email);
		}
}
