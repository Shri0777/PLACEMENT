import java.util.*;
class AgeError extends Exception{
	AgeError(String msg){
		super(msg);
	}
}
class exception{
	static void age_calc(int age) throws AgeError{
		if(age < 18){
			throw new AgeError("Invalid Age");
		}
		else{
			System.out.println("Eligible.");
		}
	}
	public static void main(String[] main){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter age : ");
		int age = sc.nextInt();
		try{
			age_calc(age);
		}catch (Exception e){
			System.out.println(e);
		}
	}
}
