package DSA.Recursion;

public class FibonacciRec {
    public static int Fibonacci( int n ){
        if ( n==0 || n==1){   // base cases
            
            return n;
        }
        

        int fibn1 = Fibonacci(n-1);
        int fin2 = Fibonacci(n-2);

        int fibn =  fibn1 +fin2;
        return fibn;




    }
    public static void main(String[] args) {
        
        System.out.println(Fibonacci(19));
        
    }
    
}
