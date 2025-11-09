package DSA.Bit;

public class IthBit {
    public static int getIthBit(int n, int i) {
        int bitmask = 1 << i;
        if ((n & bitmask) == 0) {
            return 0;
        }
        return 1;
    }
    public static int setIthBit(int n, int i ){
        int bitmask = 1<<i;
        return n|bitmask;

    }
    public static int clearIthBit(int n, int i){
        int bitmask = ~(1<<i);
        return n & bitmask;

    }

    public static void main(String[] args) {
        int n = 10;
        int i = 1;
        System.out.println("The " + i + "th bit of " + n + " is: " + getIthBit(n, i));
        System.out.println(setIthBit(10,2));
        System.out.println(clearIthBit(n, i));
 

    }
}
