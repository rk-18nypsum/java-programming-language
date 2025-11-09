package funtion;

public class PowerN {
    public static void Binary(int n) {
      int count =0;
        for (int i = 1; i <= n; i++) {
            int temp = i;         // copy of i for calculation
            int pow = 0;
            int binNum = 0;

            while (temp > 0) {
                int rem = temp % 2;
                binNum = binNum + (rem * (int) Math.pow(10, pow));
                temp = temp / 2;
                pow++;
                String str = Integer.toString(binNum);
    int[] arr = new int[str.length()];
    for (int j = 0; j < str.length(); j++) {
    arr[j] = str.charAt(j) - '0';
}
for (int k =0;k<arr.length-1; k++){
    if(arr[k] == 1 && arr[k+1]==1){
        break;

    }
    else{
        count++;
        break;
    }
}
            }

           
        }
        System.out.println(count);
    }

    public static void main(String[] args) {
        Binary(10);
    }
}


