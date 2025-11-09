package DSA.Recursion;

public class PowerNum {
    public static int PowerCal( int x, int n){

       
        if( n==1){
            return 1;
        }


        int xn = x*PowerCal(x, n-1);
        return xn;



    }
    public static void main(String[] args) {
        System.out.println(PowerCal(2,5));
        
    }
    
}
