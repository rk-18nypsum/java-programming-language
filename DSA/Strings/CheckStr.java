package DSA.Strings;

import java.util.ArrayList;

public class CheckStr {

    public static void ChkStr(String s) {
        int count = 0;
        int n = s.length();
        ArrayList<String> substrings = new ArrayList<>();
        String str = "";

        // Generate all substrings
        for (int i = 0; i < s.length(); i++) {
            str = ""; // Reset str for each new starting index
            for (int j = i; j < s.length(); j++) {
                str += s.charAt(j);
                substrings.add(str);
            }
        }

        // Count unique characters until first duplicate in the last substring
        for (int i = 0; i < str.length() - 1; i++) { // use str.length() - 1 to avoid out-of-bounds
            if (str.charAt(i) != str.charAt(i + 1)) {
                count++;
            } else {
                break;
            }
        }

        System.out.println("Last substring: " + str);
        System.out.println("Unique characters until first duplicate: " + (count + 1));
    }

    public static void main(String[] args) {
        String s = "Rajeev ";
        ChkStr(s);
    }
}
