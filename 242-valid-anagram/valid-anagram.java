class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // Convert the character into an index
            int index = c - 'a';

            // Increment its frequency
            freq[index]++;
        }

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            int index = c - 'a';

            // Decrease the frequency
            freq[index]--;

            // Check whether the frequency is negative
            if(freq[index]<0){
                return false;
            }
        }
        return true;
    }
}