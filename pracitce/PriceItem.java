package pracitce;
import java.util.*;


public class PriceItem {
    public static void main (String Args[]) {
     Scanner sc = new Scanner(System.in);
     int a = sc.nextInt();    //a = price of pencil
     int b =  sc.nextInt();    //b = price of pen
     int c= sc.nextInt();     //c = price of eraser

     int total = a + b + c;
     System.out.println("the total cost is :"+total);



    }
    
}
