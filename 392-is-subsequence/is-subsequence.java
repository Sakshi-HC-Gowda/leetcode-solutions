class Solution {
    public boolean isSubsequence(String s, String t) {
        int left=0;
        int right=0;
        if (s.length() == 0) {
            return true;
        }
            for(right=0;right<t.length();right++){
            if(s.charAt(left) == t.charAt(right)){
                left++;
            }
            if (left == s.length()) {
                return true;
            }
            }
            return left == s.length();
    }
}