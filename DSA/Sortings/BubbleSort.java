package DSA.Sortings;

public class BubbleSort {


    public static void BubSort(int arr[]){
        // for iterating till to compare each element
        for (int turn =0; turn< arr.length; turn++ ){
            // actual working and updatiion of lower & heigher number
            for(int j= 0; j<(arr.length-1)-turn; j++){   
//( -turn )because in each iteration we sort one element and in the next iteration we to iterate 1 less element tyhan earlier
                if (arr[j] > arr[j+1]){

                    int temp = arr[j];
                    arr[j] = arr[j+1] ;
                    arr[j+1] = temp;


                }
            }

        }
    }

    public static void PrintArray(int arr[]){
        System.out.print("My sorted array is:");
        for(int i =0; i<arr.length;i++){ 
           
            System.out.print( +arr[i]+ " ");
        }
    }
    public static void main(String[] args) {
        int array[] = {34,54,23,67,9,53,27};
         BubSort(array);
         PrintArray(array);




        
    }
    
}
