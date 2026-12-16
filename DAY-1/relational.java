import java.util.*;
public class relational{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int a = sc.nextInt();
		System.out.print("Enter a number : ");
		int b = sc.nextInt();
		String out = (a==b) ? "Equal" : "Not Equal";
		System.out.println(out);
	}
}
