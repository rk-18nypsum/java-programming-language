package loops;
import java.util.*;

public class SumNumber {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int counter = 1;
        int sum = 0;
        while(counter<=n){
             sum = sum+counter;
       
         counter++;
         
        }
         System.out.println(" the sum  is :"+sum);
    }
    
}
