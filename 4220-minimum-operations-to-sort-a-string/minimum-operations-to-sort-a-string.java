
class Solution {
    public int minOperations(String s) {
        int n = s.length();

        // 1. Check if already sorted
        boolean sorted = true;

        for (int i = 1; i < n; i++) {
            if (s.charAt(i) < s.charAt(i - 1)) {
                sorted = false;
                break;
            }
        }

        if (sorted) return 0;

        // 2. A reversed string of length 2 cannot be fixed
        if (n == 2) return -1;

        // 3. Find minimum and maximum characters
        char min = 'z';
        char max = 'a';

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            min = (char) Math.min(min, ch);
            max = (char) Math.max(max, ch);
        }

        // 4. One operation is enough
        if (s.charAt(0) == min ||
            s.charAt(n - 1) == max) {
            return 1;
        }

        // 5. Check the middle characters
        for (int i = 1; i < n - 1; i++) {
            if (s.charAt(i) == min ||
                s.charAt(i) == max) {
                return 2;
            }
        }

        // 6. Worst case
        return 3;
    }
}
