package DSA.Sortings;
import java.util.Arrays;


public class CountSort {
    public static void countingSort(int arr[]){
        int largest = Integer.MIN_VALUE;

        for ( int i =0; i < arr.length; i++){
            largest= Math.max(largest, arr[i]); // finding largest value in array
        }
        int count [] = new int [largest+1]; // creating a array of length largest + 1( becoz of 0)
        for( int i = 0; i< arr.length ; i++){
            count[arr[i]]++; // array[i] ki value  ko count ka index bna rhe hai
        }
         
        // sorting 
        int j =0;
        for(int i =0; i<count.length;i++){
            while(count[i]> 0){
                arr[j] =i;
                j++;
                count[i]--;
            }
        }

    }
    public static void PrintArr( int arr[]){
        for ( int i = 0; i<arr.length; i++){
            System.out.print((arr[i]) + " ");
         }
       
    }
    public static void main( String args[]){
         int arr[] = {2, 3, 1 ,7, 5, 2, 3, 0,2 ,5,2,1,3,0,1 };
         countingSort(arr);
         PrintArr(arr);
         
        

    }
}

        