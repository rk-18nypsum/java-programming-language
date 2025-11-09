package DSA.Recursion;

public class Recbasics {
    // deccreasing order  recursive function
    public static void PrintDec(int n){
        if ( n== 1){   // Base Case i.e, THIS Is the last after this function willl not be called
          System.out.print(1);
          return;
        }
        System.out.print(n + " ");
        PrintDec(n-1); // calling function aqain and again
    }

   // Increasing order recursive function
    public static void PrintInc(int n){
        if ( n==1){
            System.out.print(1 +" ");
            return;
        }
      PrintInc(n-1);
       System.out.print(n + " ");
    }


    // factorial by recursive function
    public static int Fact(int n ){
        if( n==0){
            
            return 1;
        }
        int  fnm1= Fact(n-1);

        int fn  = n * Fact(n-1); 
            return fn;


    }
    public static int Sum( int n){
        if(n==1){
            return 1;
        }
        int snm1 = Sum(n-1);
        int sn = n+ Sum(n-1);
         return sn;
    }
    public  static void main (String args[]){
        // PrintDec(10);
        
        //  System.out.println(Fact(5));
        System.out.println(Sum(10));


    }
    
}
