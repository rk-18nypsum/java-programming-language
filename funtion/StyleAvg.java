package funtion;
import java.util.Scanner;


public class StyleAvg {
    public static int Avg(int x ,int y, int z){
        int avg = (x+y+Z) / 3;
        return avg; 


    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the first number:");
        int a = sc.nextInt();
        System.out.println("Enter the second number:");
        int b = sc.nextInt();
        System.out.println("Enter the third number:");
        int c = sc.nextInt();
        int result = Avg(a, b, c);
        System.out.println("The average of three numbers is: " + result);

        
    }
    
}
