package ArrayLIST;

import java.util.ArrayList;


public class LonelyNums {
    public static ArrayList<Integer>  LoneNums(ArrayList<Integer>list,int nums[] ,int n ){
    for( int i =0;i <n;i++){
        if((i ==0|| nums[i]-nums[i-1]>1)&& (i==n-1|| nums[i+1]-nums[i]>1) ){
            list.add(nums[i]);
        }
    }
    return list;
    }
    public static void main(String[] args) {
        int nums [] = {10,9,6, 3,4};
        int n =  nums.length;
        ArrayList<Integer> list = new ArrayList<>();
        System.out.println(list);
    


        
    }
    
}
