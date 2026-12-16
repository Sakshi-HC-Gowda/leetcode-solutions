import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> ranges = new ArrayList<>();
        int n = nums.length;
        if (n == 0) {
            return ranges;
        }

        int start = nums[0];

        for (int i = 0; i < n; i++) {
            if (i == n - 1 || nums[i + 1] != nums[i] + 1) {
                if (start == nums[i]) {
                    ranges.add(String.valueOf(start));
                } else {
                    ranges.add(start + "->" + nums[i]);
                }

                if (i + 1 < n) {
                    start = nums[i + 1];
                }
            }
        }

        return ranges;
    }
}