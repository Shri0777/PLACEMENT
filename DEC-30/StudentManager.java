import java.util.*;
abstract class Person{
	private String name;
	Person(String name){
		this.name = name;	
	}
	String getName(){
		return this.name;
	}
	abstract void calculateResults();
}
class Student extends Person{
	private int m1,m2,m3;
	double average;
	Student(String name, int m1, int m2, int m3){
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
		super(name);
	}
	void calculateResults(){
		double total = m1+m2+m3;
		double average = total/3;
	}
	void display(){
		System.out.println("Name : " + getName());
		System.out.println("Mark 1 : " + this.m1);
		System.out.println("Mark 2 : " + this.m2);
		System.out.println("Mark 3 : " + this.m3);
		System.out.println("Average marks : " + average);
	}
}
void main(){
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter name : ");
	String name = sc.nextLine();
	System.out.print("Enter mark 1 : ");
	int m1 = sc.nextInt();
	System.out.print("Enter mark 2 : ");
	int m2 = sc.nextInt();
	System.out.print("Enter mark 3 : ");
	int m3 = sc.nextInt();
	Student s = new Student(name,m1,m2,m3);
	s.calculateResults();
	s.display();
}
