import java.util.*;
void main(){
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter String to check for palindrome : ");
	String r = sc.nextLine();
	String s = r.toLowerCase();
	for (int i = 0; i < s.length()/2; i++){
		if(s.charAt(i) != s.charAt(s.length()-i-1)){
			System.out.println("Not a palindrome");
			return;
		}

	}
	System.out.println("Palindrome");
}
