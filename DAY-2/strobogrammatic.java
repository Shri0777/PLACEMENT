import java.util.*;
public class strobogrammatic{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int num2 = sc.nextInt();
		int num = num2;
		int rev = 0;
		while(num != 0){
			int temp = num%10;
			int digit = 0;
			if(temp == 1 || temp == 0 || temp == 8 ){
				digit = temp;
			}
			else if(temp == 6){
				digit = 9;
			}
			else if(temp == 9){
				digit = 6;
			}else{
				System.out.println("Not a Strobogrammatic number");
				return;
			}
			rev = rev * 10 + digit;
		        num /= 10;	
		}
		if(rev == num2){
			System.out.println("The number is strobo grammatic number.");
		}
		else {
			System.out.println("The number is no strobo grammatic number.");
		}
	}
}
