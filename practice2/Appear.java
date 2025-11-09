package practice2;

public class Appear {
    public static boolean Twice(int nums[]){
          int count =0;
            for ( int i = 0; i<=nums.length-2; i++ ){
              int  target = nums[i];
              for(int j =i+1; j<=nums.length-1; j++){
                if (nums[j] == target){
                 return true;
                }

              }


            }
            return false;



    }
    public static void main(String [] args){
        int nums [] =  {1, 2, 3, 1};

         System.out.println(Twice(nums)); 
    }
    
}
