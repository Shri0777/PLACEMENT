import java.util.*;
public class logical{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int a = 30;
		int b = 5;
		int count = 0;
		while(a >= b){
			a -= b;
			count++;
		}
		System.out.print(count);
	}
}
