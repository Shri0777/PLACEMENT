
import java.util.*;
public class arithmetic{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter 1st number : ");
		int a = sc.nextInt();
		System.out.print("Enter 2nd number : ");
		int b = sc.nextInt();
		System.out.println("Sum : " + add(a,b));
		System.out.println("Diff : " + sub(a,b));
		System.out.println("Product : " + mul(a,b));
		System.out.println("Quotient : " + div(a,b));
		System.out.println("Remainder : " + mod(a,b));
		
	}
	static int add(int a, int b){
		return a+b;
	}
	static int sub(int a, int b){
		return a-b;
	}
	static int mul(int a, int b){
		return a*b;
	}
	static int div(int a, int b){
		return a/b;
	
	}
	static int mod(int a, int b){
		return a%b;
	}
}
