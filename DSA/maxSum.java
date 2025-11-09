package DSA;
 import  java.util.*;
public class maxSum {
    public static void maxSubSumArray(int number[]){
     int currSum = 0;
      int maxSum = Integer.MIN_VALUE;
    
      
      

        for ( int i = 0 ; i<number.length; i++){

            int start = i;     int sum = 0;
            

                  for (int j= i; j<number.length; j++){
                    int end = j;
                    currSum = 0;
                    for (int k = start ; k <= end; k++){

                        System.out.print(number[k]);
                        currSum += number[k];
                        

                    }
                    System.out.println();
                   
                System.out.println( "my " +"(" +i +"," +j +")"+"th current subrray sum is " +currSum);
                    if (maxSum < currSum){
                        maxSum = currSum;
                    }
                   
                  System.out.println();
          
            }
          System.out.println();

        }
       
    }
          
          
    public static void main(String[] args) {

        int num [] = {1,-2,6,-1,3};
       maxSubSumArray(num);
        

    }
    
}

