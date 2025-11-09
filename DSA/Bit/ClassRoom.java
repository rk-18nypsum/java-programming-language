public class ClassRoom {
    
    public static void changeArr(int arr[], int i , int val){
        // Base case
        if (i == arr.length) {
            PrintArr(arr); // Print array only when fully filled
            return;       // Stop recursion
        }

        // Recursive step
        arr[i] = val;
        changeArr(arr, i + 1, val + 1);

        // After recursion, subtract 2 as your requirement
        arr[i] = arr[i] - 2;
    }

    public static void PrintArr(int arr[]){
        for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = new int[5];
        changeArr(arr, 0, 1);
        PrintArr(arr);
        // Don't print here, because backtracking has changed the array
    }
}
