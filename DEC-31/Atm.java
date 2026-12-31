import java.util.*;
class Account{
	private int balance = 10000;
	int getter(){
		return this.balance;
	}
	void setter(int amount){
		this.balance = amount;
	}
}
class InvalidAmount extends Exception{
	InvalidAmount(String msg){
		super(msg);
	}
}
class atm{
	Account acc = new Account();
	void withdraw(int withdraw_amount) throws InvalidAmount {
		if(withdraw_amount <= acc.getter()){
			int n = acc.getter() - withdraw_amount;
			acc.setter(n);
			System.out.println("Successfully withdrawed.");
		}
		else{
			throw new InvalidAmount("Entered amount is greater than available balance, please enter a valid amount");
		}
	}
	void deposit(int deposit_amount){
		int n = acc.getter() + deposit_amount;
		acc.setter(n);
		System.out.println("Successfully Deposited");
	}
	void display(){
		System.out.println("The available balance is : " + acc.getter());
	}
}
void main(){
	atm acc = new atm();
       	Scanner sc = new Scanner(System.in);
	System.out.print("Do you want to withdraw or deposit(w/D) : ");
	char choice = sc.nextLine().charAt(0);
	if(choice == 'w' || choice == 'W'){
		try{
			acc.display();
			System.out.print("Enter amount to be withdrawn : ");
			int n = sc.nextInt();
			acc.withdraw(n);
			acc.display();
		}catch(Exception e){
			System.out.println(e);
		}
	}
	else if(choice == 'd' || choice == 'D'){
		acc.display();
		System.out.print("Enter amount to deposit : ");
		int n = sc.nextInt();
		acc.deposit(n);
		acc.display();
	}
}
