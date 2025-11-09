package DSA.Bit;

public class SetBits {
    public static int SetBit(int n){
        int count =0; 
         while(n >0){
             if ((n&1)!=0){ // checking lsb value 0 or 1
            count++;
            
        }
       n= n>>1;
         }
       return  count;

    }

    public static void main(String[] args) {
        System.out.println(SetBit(19));
        
    }
    
}
