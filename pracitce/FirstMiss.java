package pracitce;

public class FirstMiss {
    public static int firstMissingpve(int nums []){
        int n = nums.length;

        int hi = Integer.MAX_VALUE;
        for( int  i =0; i<n; i++){
            if(nums[i]>0){
                hi = nums[i];
            }

        }
        int ar[] = new int[hi+1];
        for( int i =0; i<ar.length; i++){
            if(nums[i] >0) {
                ar[nums[i]]++;
            }
        }
        for( int i =1; i<ar.length; i++){
            if(ar[i]==0){
                return i;
            }
        }

        return hi+1;


    }

    public static void main(String[] args) {
         int nums[] = {3,4,-1,1};
            System.out.println(firstMissingpve(nums));

        
    }
    
}
