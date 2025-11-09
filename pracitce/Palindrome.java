package pracitce;
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");

        int num =sc.nextInt();
        int originalNum = num;
        int rev = 0;

        while(num != 0)
        {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num /= 10;

        }
        System.out.println(rev);
        if (originalNum == rev)
        {
            System.out.println(originalNum + " is a Palindrome");
        }
        else
        {
            System.out.println("Not a Palindrome");
        }


        
    }
    
}
