package funtion;

public class DBinary {
    public static void Binary(int n) {
        int pow =0;
        int binNum = 0;
        int count = 0;
        for (int i =1; i<=n; i++){
            int rem = i%2;
             binNum = binNum+ (rem*(int)Math.pow(10,pow));
            i = i/2;
            pow++;
              // System.out.print(binNum);
        String str = Integer.toString(binNum);
    int[] arr = new int[str.length()];
    for (int j = 0; j < str.length(); j++) {
    arr[j] = str.charAt(j) - '0';
}
for (int k =0;k<arr.length-1; k++){
    if(arr[k] == 1 && arr[k+1]==1){
        continue;

    }
    else{
        count++;
    }
}
        }
System.out.print(count);
        
    }
    public static void main(String[] args) {
       
        Binary(13);
    }
    
}
