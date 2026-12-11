//Programmer: Javan Graber
//Date: 12/8/26
//Title: Teacher Class


package javanproject;

public class Teacher extends Person {
	protected String degree;
	protected String university;
	protected int yearsOfTeaching;
	
	public Teacher() {
		System.out.println("Enter the degree: ");
    	degree = userinput.nextLine();
    	
    	System.out.println("Enter the university: ");
    	university = userinput.nextLine();
    	
    	System.out.println("Enter the number of years taught: ");
    	yearsOfTeaching = userinput.nextInt();
    	userinput.nextLine();
	}
	
	public void beginClassSession() {
		System.out.println("Alright class! Listen up!");
		System.out.println(".......................");
		System.out.println(".......................");
		System.out.println("That's all for today. Class dismissed.");
	}
	
	public void gradeStudentPapers() {
		System.out.println("Hmmm...I really like the development here...");
		System.out.println("This paper needs more of a structure...");
		System.out.println("Wow, that person did great! And that should be all I need to do!");
	}
}
