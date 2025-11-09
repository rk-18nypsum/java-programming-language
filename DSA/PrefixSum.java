package DSA;
 import  java.util.*;
public class PrefixSum {
    public static void maxSubSumArray(int number[]){
     int currSum = 0;
      int maxSum = Integer.MIN_VALUE;

      // new logic to reduce the time complexity
      int prefix[] = new int [ number.length];

      prefix[0] = number[0];
      //calculate prefix array
      for (int i = 1; i<prefix.length; i++){
        prefix[i] = prefix[i-1] +number[i];
      }
    
      
        for ( int i = 0 ; i<number.length; i++){

            int start = i;     int sum = 0;
            

                  for (int j= i; j<number.length; j++){
                    int end = j;
                    currSum =  start == 0 ? prefix[end ]:prefix[end] - prefix[start -1];


                    if (maxSum < currSum){
                        maxSum = currSum;
                    }
                
            }
          

        }
        System.out.println("max sum is : " +maxSum);
       
    }
          
          
    public static void main(String[] args) {

        int num [] = {1,-2,6,-1,3};
       maxSubSumArray(num);
        

    }
    
}

