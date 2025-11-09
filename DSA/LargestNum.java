package DSA;
import java.util.*;

public class LargestNum {

    // Method to find the smallest number in the array
    public static int SmllestNUm(int number[]) {
        int smallest = Integer.MAX_VALUE;
        for (int i = 0; i < number.length; i++) {
            if (smallest > number[i]) {
                smallest = number[i];
            }
        }
        return smallest; // Return the final smallest value
    }

    public static void main(String[] args) {
        int num[] = {2, 5, 12, 7, 89, 8, 32};
        int number[] = {4, 54, 7, 23, 5, 2, 66, 14};

        // Find largest number
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < num.length; i++) {
            if (largest < num[i]) {
                largest = num[i];
            }
        }
        System.out.println("Largest number is: " + largest);

        // Find smallest number using the method
        int smallest = SmllestNUm(number);
        System.out.println("Smallest number is: " + smallest);
    }
}
