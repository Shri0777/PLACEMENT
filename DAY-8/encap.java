import java.util.*;
public class encap{
	private int balance = 1000;
	void deposit(int n){
		balance += n;
	}
	void withdraw(int n){
		if(n <= balance){
			balance -= n;
		}
		else{
			System.out.println("Balance not sufficient");
		}
	}
	void display(){
		System.out.println("The current balance is " + balance);
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		encap b = new encap();
		System.out.print("Enter an option (1 for deposit / 2 for withdraw) : ");
		int input = sc.nextInt();
		if(input == 1){
			System.out.print("Enter amount to deposit : ");
			int n = sc.nextInt();
			b.deposit(n);
			b.display();
		}
		else if(input == 2){
			System.out.print("Enter amount to withdraw : ");
			int n = sc.nextInt();
			b.withdraw(n);
			b.display();
		}
		else{
			System.out.println("Enter a valid option!");
		}
	}
}
