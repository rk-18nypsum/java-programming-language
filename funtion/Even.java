import java.util.Scanner;

public class Even {
    public static void isEven( ){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number");
        int a=sc.nextInt();
        if (a%2==0){
            System.out.print(+a);
            System.out.println(" is even");   
            }
        else{
             System.out.print(+a);
            System.out.println("is odd");
        }
    }
   

    public static void main(String[] args) {
       

        isEven();
      
        
    }
    
}
