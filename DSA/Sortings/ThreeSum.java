package DSA.Sortings;
import java.util.*;

public class ThreeSum {

    public static List<List<Integer>> Sum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        
        List<List<Integer>> res = new ArrayList<>();
        Set<List<Integer>> s = new HashSet<>();

        for (int i = 0; i < n - 2; i++) {
            int low = i + 1;
            int high = n - 1;

            while (low < high) {
                int sum = nums[i] + nums[low] + nums[high];

                if (sum == 0) {
                    s.add(Arrays.asList(nums[i], nums[low], nums[high]));
                    low++;
                    high--;
                } else if (sum < 0) {
                    low++;
                } else {
                    high--;
                }
            }
        }

        res.addAll(s); // convert set to list
        return res;
    }

    public static void main(String[] args) {
        int[] nums = {-4, -1, -1, 0, 1, 2};
        List<List<Integer>> result = Sum(nums);
        System.out.println(result);
    }
}
