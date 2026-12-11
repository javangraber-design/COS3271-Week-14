//Programmer: Javan Graber
//Date: 12/11/26
//Title: Student APP

package javanproject;
import java.util.Scanner;

//Create the main class containing the mainline
public class MyProject {   
    static Scanner userinput = new Scanner(System.in); 
	
	//Create the mainline
	public static void main (String[] args){
		try {
			//Ask for the number of students to create
			System.out.println("How many students would you like to create?");
			int studentNumber = userinput.nextInt();
			userinput.nextLine();
			Student[] students = new Student[studentNumber];
			
			//Ask for the number of people to create
			System.out.println("How many people would you like to create?");
			int peopleNumber = userinput.nextInt();
			userinput.nextLine();
			Person[] people = new Person[peopleNumber];
			
			//Create the students
			for (int i = 0; i < studentNumber;i++) {
				System.out.println("Creating Students");
				System.out.println("*********************");
				students[i] = new Student();
				System.out.println("Student #" + (i + 1) + " created!\n");
			}
			
			//Create the people
			for (int i = 0; i < peopleNumber;i++) {
				System.out.println("Creating People");
				System.out.println("*********************");
				people[i] = new Person();
				System.out.println("Person #" + (i + 1) + " created!\n");
			}
			
			//Ask the user if they want to focus on a student or a person
			int number = 10;
			while (number != 0) {
				
				//Initialize the variable again for after the loop
				number = 10;
				while ((number != 1) && (number != 2) && (number != 0)) {
					System.out.println("Would you like to focus on a person or a student (Enter 1 or 2, or also 0 to stop): ");
					number = userinput.nextInt();
					userinput.nextLine();
				}
				
				//If they want to focus on a person...
				if (number == 1) {
					//Give the current people
					System.out.println("Here are the current people:");
					for (int j = 0; j < peopleNumber; j++) {
						System.out.println();
						System.out.println("Person #" + (j + 1));
						people[j].getPersonInfo();
					}
		
			    	//Ask for the specific person
					int focus = 10;
			    	while ((focus > peopleNumber) || (focus < 0)) {
				    	System.out.println();
				    	System.out.println("Enter the person number (as an integer like 1, 2, or 3) that you want to focus on (or type 0 to stop).");
						focus = userinput.nextInt();
						userinput.nextLine();
			    	}
			    	
			    	if (focus != 0) {
				    	System.out.println("Alright! You selected to focus on person #" + focus);
				    	focus = focus - 1;
				    	
				    	//Show the options
				    	System.out.println();
				    	System.out.println(" 1. Say A Greeting");
				    	System.out.println(" 2. Say a Prayer");
				    	System.out.println(" 3. Take a Nap");
				    	System.out.println(" 4. Eat Something");
				    	System.out.println(" 5. Get the Name");
				    	System.out.println(" -------------------------");
				    	System.out.println(" 6. Change the First Name");
				    	System.out.println(" 7. Change the Last Name");
				    	System.out.println(" 8. Change the Gender");
				    	System.out.println(" 9. Change the Age");
				    	System.out.println("10. Change the Weight");
				    	System.out.println("11. Change the Height");
				    	System.out.println("12. Change the Ethnic Group");
				    	System.out.println("13. Change the Religion");
				    	System.out.println("14. See Information");
						//Initialize the choice
						int choice = 10;
						
						//Go until the user enters 0
						while (choice != 0) {
							
							try {
								System.out.println();
								System.out.println("Please enter the number for your choice (it must be an integer) or enter 0 to stop: ");
								choice = userinput.nextInt();
								userinput.nextLine();
								
								//Based on the selection, call the required function by the menu order
								if (choice == 14) {
							    	people[focus].getPersonInfo();
								}
								if (choice == 1) {
									people[focus].sayGreeting(people[focus].firstName);
								}
								else if (choice == 2) {
									people[focus].sayPrayer(people[focus].religion);
								}
								else if (choice == 3) {
									people[focus].takeNap();
								}
								else if (choice == 4) {
									people[focus].eatSomething();
								}
								else if (choice == 5) {
									System.out.println("Person full name: " + people[focus].getName(people[focus].firstName, people[focus].lastName));
								}
								else if (choice == 6) {
									System.out.println("Enter the new first name: ");
									String newUserFirstName = userinput.nextLine();
									people[focus].setFirstName(newUserFirstName);
								}
								else if (choice == 7) {
									System.out.println("Enter the new last name: ");
									String newUserLastName = userinput.nextLine();
									people[focus].setLastName(newUserLastName);
								}
								else if (choice == 8) {
									System.out.println("Enter the new gender: ");
									String newUserGender = userinput.nextLine();
									people[focus].setGender(newUserGender);
								}
								else if (choice == 9) {
									System.out.println("Enter the new age: ");
									int newUserAge = userinput.nextInt();
									userinput.nextLine();
									people[focus].setAge(newUserAge);
								}
								else if (choice == 10) {
									System.out.println("Enter the new weight: ");
									double newUserWeight = userinput.nextDouble();
									userinput.nextLine();
									people[focus].setWeight(newUserWeight);
								}
								else if (choice == 11) {
									System.out.println("Enter the new height: ");
									String newUserHeight = userinput.nextLine();
									people[focus].setHeight(newUserHeight);
								}
								else if (choice == 12) {
									System.out.println("Enter the new ethnic group: ");
									String newUserEthnicGroup = userinput.nextLine();
									people[focus].setEthnicGroup(newUserEthnicGroup);
								}
								else if (choice == 13) {
									System.out.println("Enter the new religion: ");
									String newUserReligion = userinput.nextLine();
									people[focus].setReligion(newUserReligion);
								}
								
			
								//Check for numbers beyond the specified options
								else if (choice > 14 || choice < 0) {
									System.out.println("Sorry, that integer was not a valid option!");
								}
							//Catch any exceptions for invalid input
							} catch (Exception e) {
								System.out.println("That choice was not valid. Please enter a valid integer!");
								userinput.nextLine();
							}
						}
			    	}
			    	

				}
				//If they want to focus on a student...
				else if (number == 2) {
					//Display the current students
					System.out.println("Here are the current students:");
					
					for (int j = 0; j < studentNumber; j++) {
						System.out.println();
						System.out.println("Student #" + (j + 1));
						students[j].getStudentInfo();
					}
		
			    	//Ask for the specific student
					int focus = 10;
			    	while ((focus > studentNumber) || (focus < 0)) {
				    	System.out.println();
				    	System.out.println("Enter the student number (as an integer like 1, 2, or 3) that you want to focus on (or 0 to stop).");
						focus = userinput.nextInt();
						userinput.nextLine();
			    	}
			    	if (focus != 0) {
				    	System.out.println("Alright! You selected to focus on student #" + focus);
				    	focus = focus - 1;
				    	
				    	//Show the options
				    	System.out.println();
				    	System.out.println(" 1. Say A Greeting");
				    	System.out.println(" 2. Say a Prayer");
				    	System.out.println(" 3. Take a Nap");
				    	System.out.println(" 4. Eat Something");
				    	System.out.println(" 5. Get the Name");
				    	System.out.println(" 6. Go to Class");
				    	System.out.println("---------------------------");
				    	System.out.println(" 7. Change the First Name");
				    	System.out.println(" 8. Change the Last Name");
				    	System.out.println(" 9. Change the Gender");
				    	System.out.println("10. Change the Age");
				    	System.out.println("11. Change the Weight");
				    	System.out.println("12. Change the Height");
				    	System.out.println("13. Change the Ethnic Group");
				    	System.out.println("14. Change the Religion");
				    	System.out.println("15. Change the Major");
				    	System.out.println("16. Change the Class Rank");
				    	System.out.println("17. Change the Email");
				    	System.out.println("18. See Information");
				    	
				    	
						//Initialize the choice
						int choice = 10;
						
						//Go until the user enters 0
						while (choice != 0) {
							
							try {
								System.out.println();
								System.out.println("Please enter the number for your choice (it must be an integer) or enter 0 to stop: ");
								choice = userinput.nextInt();
								userinput.nextLine();
								
								//Based on the selection, call the required function by the menu order
								if (choice == 18) {
							    	students[focus].getStudentInfo();
								}
								if (choice == 1) {
									students[focus].sayGreeting(students[focus].firstName);
								}
								else if (choice == 2) {
									students[focus].sayPrayer(students[focus].religion);
								}
								else if (choice == 3) {
									students[focus].takeNap();
								}
								else if (choice == 4) {
									students[focus].eatSomething();
								}
								else if (choice == 5) {
									System.out.println("Person full name: " + students[focus].getName(students[focus].firstName, students[focus].lastName));
								}
								else if (choice == 6) {
									students[focus].goToClass();
								}
								
								else if (choice == 7) {
									System.out.println("Enter the first name: ");
									String newUserFirstName = userinput.nextLine();
									students[focus].setFirstName(newUserFirstName);
								}
								else if (choice == 8) {
									System.out.println("Enter the new last name: ");
									String newUserLastName = userinput.nextLine();
									students[focus].setLastName(newUserLastName);
								}
								else if (choice == 9) {
									System.out.println("Enter the new gender: ");
									String newUserGender = userinput.nextLine();
									students[focus].setGender(newUserGender);
								}
								else if (choice == 10) {
									System.out.println("Enter the new age: ");
									int newUserAge = userinput.nextInt();
									userinput.nextLine();
									students[focus].setAge(newUserAge);
								}
								else if (choice == 11) {
									System.out.println("Enter the new weight: ");
									double newUserWeight = userinput.nextDouble();
									userinput.nextLine();
									students[focus].setWeight(newUserWeight);
								}
								else if (choice == 12) {
									System.out.println("Enter the new height: ");
									String newUserHeight = userinput.nextLine();
									students[focus].setHeight(newUserHeight);
								}
								else if (choice == 13) {
									System.out.println("Enter the new ethnic group: ");
									String newUserEthnicGroup = userinput.nextLine();
									students[focus].setEthnicGroup(newUserEthnicGroup);
								}
								else if (choice == 14) {
									System.out.println("Enter the new religion: ");
									String newUserReligion = userinput.nextLine();
									students[focus].setReligion(newUserReligion);
								}
								else if (choice == 15) {
									System.out.println("Enter the new major: ");
									String newUserMajor = userinput.nextLine();
									students[focus].setMajor(newUserMajor);
								}
								else if (choice == 16) {
									System.out.println("Enter the new class rank: ");
									String newUserRank = userinput.nextLine();
									students[focus].setRank(newUserRank);
								}
								else if (choice == 17) {
									System.out.println("Enter the new email: ");
									String newUserEmail = userinput.nextLine();
									students[focus].setEmail(newUserEmail);
								}
			
								//Check for numbers beyond the specified options
								else if (choice > 18 || choice < 0) {
									System.out.println("Sorry, that integer was not a valid option!");
								}
							//Catch any exceptions for invalid input
							} catch (Exception e) {
								System.out.println("That choice was not valid. Please enter a valid integer!");
								userinput.nextLine();
							}
						}
			    	}

					
				}
				else {
					System.out.println("Thanks for using this program!");
				}
			}
		//Catch any exceptions
		} catch (Exception e) {
			System.out.println("Something you entered was not valid. Make sure you enter valid information!");
		}
	}
		
}
