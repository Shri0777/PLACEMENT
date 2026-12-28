import java.util.*;
class InvalidMarks extends Exception{
	InvalidMarks(String msg){
		super(msg);
	}
}
void main(){
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter Student name : ");
	String name = sc.nextLine();
	System.out.print("Enter marks : ");
	int marks = sc.nextInt();
	try{
		if(marks < 0 || marks > 100){
			throw new InvalidMarks("Invalid marks");
		}
		else{
			if(marks >= 50){
				System.out.println(name + " is eligible. ");
			}
			else{
				System.out.println(name + " is not eligible. ");
			}
		}
	}catch(Exception e){
		System.out.println(e);
	}
	
}
