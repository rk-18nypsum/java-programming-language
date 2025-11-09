package funtion;

import java.util.Scanner;
public class JobAvg {

    public static void CalculateAvg(){
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int avg = (a + b + c) / 3;
        System.out.println("The average of three numbers is: " + avg);
        sc.close();
    
       
    }

     public static void main(String[] args) {
        
        CalculateAvg();
    }

}
 