package DSA.Recursion;

public class TilingProblem {
    public static int TilingSol(int n ){ // 2*n (floor size)
        // basae case
        if(n==0 || n==1){
            return 1;
        }
        // kaam 
        //vertical choice
        int fnm1 = TilingSol(n-1);


        // horizontal chooice
        int fnm2 = TilingSol(n-2);
        int totalWays = fnm1+ fnm2;
        return totalWays;


    }
    public static void main(String[] args) {
        System.out.println(TilingSol(5));
        
    }
    
}
