
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        if (s.length() > t.length()) {
            return false;
        }

        int i0 = 0;
        int i1 = 0;

        for (int j = 0; j < t.length(); j++) {

            // 1. Try matching with replacement allowed
            if (i1 < s.length() && s.charAt(i1) == t.charAt(j)) {
                i1++;
            }

            // 2. Reserve one character for replacement
            i1 = Math.max(i1, i0 + 1);

            // 3. Try matching without replacement
            if (i0 < s.length() && s.charAt(i0) == t.charAt(j)) {
                i0++;
            }
        }

        return i1 >= s.length();
    }
}
