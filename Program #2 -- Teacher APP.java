//Programmer: Javan Graber
//Date: 12/8/26
//Title: Teacher APP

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
			
			//Ask for the number of teachers to create
			System.out.println("How many teachers would you like to create?");
			int teacherNumber = userinput.nextInt();
			userinput.nextLine();
			Teacher[] teachers = new Teacher[teacherNumber];
			
			//Ask for the number of people to create
			System.out.println("How many people would you like to create?");
			int peopleNumber = userinput.nextInt();
			userinput.nextLine();
			Person[] people = new Person[peopleNumber];
			
			int total = studentNumber + teacherNumber + peopleNumber;
			
			//Create the students
			for (int i = 0; i < studentNumber;i++) {
				System.out.println("Creating Students");
				System.out.println("*********************");
				students[i] = new Student();
				System.out.println();
				System.out.println("Student #" + (i + 1) + " created!\n");
			}
			
			//Create the teachers
			for (int i = 0; i < teacherNumber;i++) {
				System.out.println("Creating Teachers");
				System.out.println("*********************");
				teachers[i] = new Teacher();
				System.out.println();
				System.out.println("Teacher #" + (i + 1) + " created!\n");
			}
			
			//Create the people
			for (int i = 0; i < peopleNumber;i++) {
				System.out.println("Creating People");
				System.out.println("*********************");
				people[i] = new Person();
				System.out.println();
				System.out.println("Person #" + (i + 1) + " created!\n");
			}
			
			//Display everyone
			int personNumber = 0;
			System.out.println("All Persons Created");
			System.out.println("*************************");
			for (int i = 0; i < studentNumber; i++) {
				personNumber++;
				System.out.println("Person " + personNumber + ": " + students[i].firstName + " " + students[i].lastName + ", age " + students[i].age + ", student");
			}
			for (int i = 0; i < teacherNumber; i++) {
				personNumber++;
				System.out.println("Person " + personNumber + ": " + teachers[i].firstName + " " + teachers[i].lastName + ", age " + teachers[i].age + ", teacher");
			}
			for (int i = 0; i < peopleNumber; i++) {
				personNumber++;
				System.out.println("Person " + personNumber + ": " + people[i].firstName + " " + people[i].lastName + ", age " + people[i].age);
			}
			
		//Catch any exceptions
		} catch (Exception e) {
			System.out.println("Something you entered was not valid. Make sure you enter valid information!");
		}
	}
		
}
