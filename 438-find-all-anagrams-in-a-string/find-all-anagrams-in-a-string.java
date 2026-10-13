
import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();

        if (p.length() > s.length()) {
            return result;
        }

        int[] pFreq = new int[26];
        int[] windowFreq = new int[26];

        // Count characters in p
        for (char c : p.toCharArray()) {
            pFreq[c - 'a']++;
        }

        // Count characters in the first window
        for (int i = 0; i < p.length(); i++) {
            windowFreq[s.charAt(i) - 'a']++;
        }

        int k = p.length();

        // Check the first window
        if (Arrays.equals(pFreq, windowFreq)) {
            result.add(0);
        }

        // Slide the window
        for (int i = k; i < s.length(); i++) {
            // Remove the character leaving the window
            windowFreq[s.charAt(i - k) - 'a']--;

            // Add the character entering the window
            windowFreq[s.charAt(i) - 'a']++;

            // Compare frequencies
            if (Arrays.equals(pFreq, windowFreq)) {
                result.add(i - k + 1);
            }
        }

        return result;
    }
}
