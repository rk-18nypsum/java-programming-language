package DSA.Recursion;

public class TOh {
    public static void towerOfHanoi(int n ,char A, char C, char B){
        if( n==0) return;
        towerOfHanoi( n-1 , A, B, C);
        System.out.println(A + "to" +C);
        towerOfHanoi( n-1 ,B,C,A);


    }
    public static void main(String[] args) {
        towerOfHanoi( 3, 'A','C','B');
        
    }
    
}
