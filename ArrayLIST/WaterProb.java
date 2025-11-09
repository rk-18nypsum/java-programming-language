package ArrayLIST;
import java.util.*;

public class WaterProb {
    public static int storeWater(ArrayList<Integer> height ){
        int maxWater=0;
         int lp =0;
         int rp = height.size()-1;

          while(lp<rp){
            //calculate water area;
            int ht = Math.min(height.get(lp),height.get(rp));
            int width = rp-lp;

            int currWater = ht*width;
            maxWater = Math.max(maxWater,currWater);

            // condtion of pointer
           
                if(height.get(lp)<height.get(rp)){
                    lp++;
                }
                else rp--;
            }
            return maxWater;

          }
          
    
    public static void main(String[] args) {


        
       
        ArrayList<Integer> height = new ArrayList<>();
       height.add(1);
        height.add(8);
         height.add(6);
        height.add(2);
        height.add(5);
         height.add(4);
       height.add(8);
         height.add(3);
         height.add(7);
         System.out.println(storeWater(height));
        
        
      
        // for(int i = 0; i<list.size();i++){
        //     for ( int j =i+1; j<list.size(); j++){
        //         int ht = Math.min(list.get(i),list.get(j));
        //          int width = j-i;
        //          int currWater= ht*width ;
        //       maxWater= Math.max(maxWater,currWater);
                

        //     }
            
        //     }
        //     System.out.println(maxWater);


        }
        
    }
    

