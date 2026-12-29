import java.util.*;
class Student{
	private int marks;
	String name;
	Student(String name, int marks){
		this.name = name;
		setMarks(marks);
	}
	public void setMarks(int marks){
		if(marks <= 100 && marks >= 0){
			this.marks = marks;
		}
		else{
			System.out.println("Enter a valid mark");
			this.marks = 0;
		}
	}
	public int getMarks(){
		return this.marks;
	}
	public void display(){
		System.out.println(this.name + "      " + this.marks);	
	}
}
class StudentMarkManager{

	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Student name : ");
		String name = sc.nextLine();
		System.out.print("Enter marks of " + name + " : ");
		int marks = sc.nextInt();
		sc.nextLine();
		Student student = new Student(name, marks);
		student.display();
		System.out.print("Do you want to make any changes to the marks (y/N) : ");
		char choice = sc.nextLine().charAt(0);
		if(choice == 'y' || choice == 'Y'){
			System.out.print("Enter marks : ");
			int marks_1 = sc.nextInt();
		      	student.setMarks(marks_1);	
			student.display();
		}
		else if(choice == 'n' || choice == 'N'){
			System.out.print("Thank you");
		}
		else{
			System.out.print("Enter valid option");
		}
	}
	
}
