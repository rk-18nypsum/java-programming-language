package loops;
import java.util.*;

public class PrintNumber {
    public static void main (String args[]) {
        Scanner sc = new Scanner(System.in);
        int counter = 1;
        int n = sc.nextInt();
        while (counter <=n) {      //print number 1 to 10
            
            System.out.print(counter+ " ");
            counter++;
        }
    }
    
}
