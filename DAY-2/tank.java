import java.util.*;
public class tank{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter capacity of tank : ");
		int capacity = sc.nextInt();
		int max = capacity;
		System.out.print("Enter the amount of water to be added everyday : ");
		int l = sc.nextInt();
		int day = 1;
		while(capacity != 0){
			capacity += l;
			if (capacity > max){
				capacity = max;
			}
			capacity -= day;
			if(capacity != 0){
				day++;
			}
		}
		System.out.println("The number days required for emptying the tank (is/are) : " + day);
	}
}
