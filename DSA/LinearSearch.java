package DSA;

public class LinearSearch {

    public static int Search(int num[],int target){

        for (int i = 0; i<num.length;i++){
            if(num[i] == target){
                return i;

            }
        }

          return-1;

}

//only one return is possible 
    public static void main(String[] args) {
        int num[] = {2,4,6,8,10,12,14,16};
        int target = 18;
        int ans = Search(num,target);

        if (ans == -1){
            System.out.println("target not found");
        }else{
            System.out.println("target is at index: " + ans);
        }
        

    }
    
}

