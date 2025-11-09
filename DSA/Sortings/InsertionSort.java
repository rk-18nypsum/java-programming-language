package DSA.Sortings;
import java.util.*;

public class InsertionSort {

    // Function to perform insertion sort
    public static void insertion(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int curr = arr[i];
            int prev = i - 1;

            // Shift elements to make space for the current element
            while (prev >= 0 && arr[prev] > curr) {
                arr[prev + 1] = arr[prev];
                prev--;
            }

            // Place the current element at the correct position
            arr[prev + 1] = curr;
        }
    }

    public static void main(String args[]) {
        int arr[] = {5, 4, 3, 2, 1};

        // Call the insertion sort method
        insertion(arr);

        // Print the sorted array
        System.out.println("Sorted Array: " + Arrays.toString(arr));
    }
}
