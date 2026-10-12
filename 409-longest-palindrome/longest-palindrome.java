class Solution {
    public int longestPalindrome(String s) {
        int[] freq = new int[128];
         int length = 0;
        //Count character frequencies here
        for (int i = 0; i < s.length(); i++) {
            // Get the character at index i
            char c = s.charAt(i);
            freq[c]++;
        }

        //Calculate the maximum palindrome length
        for (int f : freq) {
            length += 2 * (f / 2);
        }
        for (int f : freq) {
            if (f % 2 == 1) {
                length++;
                break;
                }
            }
            return length;
        }
    }
