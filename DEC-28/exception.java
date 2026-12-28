import java.util.*;

class AgeNotFound extends Exception{
	AgeNotFound(String msg){
		super(msg);
	}
}
void main(){
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter age : ");
	int age =  sc.nextInt();
	try{
		if(age <= 0){
			throw new AgeNotFound("Invalid age");
		}
		else{
			if(age >= 18){
				System.out.println("Eligible");
			}
			else{
				System.out.println("Not eligible");
			}
		}
	}catch(Exception e){
		System.out.println(e);
	}
}
