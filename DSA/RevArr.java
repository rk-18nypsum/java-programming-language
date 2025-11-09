package DSA;
import java.util.*;

public class RevArr {
    public static void reverse(int arr[] ){
        int start = 0;
        int end = arr.length-1;
        while(start<end){
            int temp  = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
           
            
        }

    }
    public static void main(String[] args) {
        int arr[] = {2, 5, 8 , 9,14,27};
        int n = arr.length;
        reverse(arr );
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        
    }
    
}
