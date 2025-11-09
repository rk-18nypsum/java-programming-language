package DSA;

public class SubArray {
    public static void PrintSubArray(int number[]){

        for ( int i = 0 ; i<number.length; i++){

            int start = i;     int sum = 0;
                  for (int j= i; j<number.length; j++){
                    int end = j;
                    for (int k = start ; k <= end; k++){
                        
                        System.out.print(number[k]+" ");
                       

                        
                       sum += number[k];

                     

                    }
                   
                  System.out.println();
          
          

            }
          System.out.println();

    
    
        
          
        }
        
                
             
               
                
            
      
           

    }
          
          
    public static void main(String[] args) {

        int num [] = {3,6,7,1,9,14,32};
        PrintSubArray(num);
        

    }
    
}

