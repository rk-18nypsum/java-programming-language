package DSA.Recursion;

public class Occurence {

   
        public static int firstOccur( int arr[], int key, int i){
            if( i== arr.length){ //Base case
                return -1;

            }
            if(arr[i] == key){
                return i;

            }
            return firstOccur(arr, key, i+1);

        
        
    }
     public static int lastOccur( int arr[], int key, int i){

        if (i == arr.length) {  // Base case
            return -1;
        }

        int isfound =lastOccur(arr,key, i+1 );
         
         if(isfound == -1 && arr[i] == key){
            return i;
         }
         
         return isfound;

     }
    public static void main(String[] args) {
         int arr[] = { 8,3,6,9,5,10,2,5,3,8,3,5,11};
        // System.out.println(firstOccur(arr, 5, 0));
        System.out.println(lastOccur(arr,3 , 0));
        
    }
    
}
