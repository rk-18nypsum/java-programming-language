package DSA;
import java.util.*;
// import java.util.Scanner;

public class ArrayIntro {
    public static void main(String[] args) {
        int arr1[] = new int[30];
        
        Scanner sc = new Scanner(System.in);
        
       System.out.println("enter the elements of array");
        arr1[0] = sc.nextInt();
        arr1[1] = sc.nextInt();
        arr1[2] = sc.nextInt();

        System.out.println("first element is: " + arr1[0]);
        System.out.println("second element is: " + arr1[1]);
        System.out.println("third element is: " + arr1[2]);

      //updated 
        arr1[1] =50;
        System.out.println("updated second element is: " + arr1[1]);

        System.out.println("length of array is : " + arr1.length);


    }
    
}
