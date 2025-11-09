package DSA.Strings;

public class reverseStr {
    public static String reverse(String str){
        int n = str.length();
        StringBuilder ab = new StringBuilder();
        for ( int i = n-1; i>=0;i--){
            ab.append(str.charAt(i));
        }
        return ab.toString();

        }
        public static void main(String[] args) {
        String str = "john is a good coder";
        String result = reverse(str);
        System.out.println(result); // Output: "nhoj si a doog redoc
        
    }
    

    }
    
    

