package loops;

public class ReverseNum {
    public static void main(String args[]) {
        int n = 78365;

        while ( n>0){
            int lastDigit = n%10;
            System.out.print(lastDigit);
            n = n/10;
        }
      
    }
    
}
