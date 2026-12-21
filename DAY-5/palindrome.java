import java.util.*;
public class palindrome{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string to check if it is a palindrome : ");
        String str = sc.nextLine();
        String low = str.toLowerCase();
        int left = 0;
        int right = low.length() - 1;

        while(left < right){
            if(low.charAt(left) != low.charAt(right)){
                System.out.println("Not a palindrome");
                return;
            }
            left++;
            right--;
        }
        System.out.println("It is a palindrome");
    }
}
