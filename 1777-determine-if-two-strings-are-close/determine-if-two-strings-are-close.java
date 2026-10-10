class Solution {
    public boolean closeStrings(String word1, String word2) {
        int n=word1.length();
        int m=word2.length();
        if(n!=m)
        return false;

        //frequency-counting
        int freq1[]=new int[26];
        int freq2[]=new int[26];

        for (int i = 0; i < n; i++) {
            char c=word1.charAt(i);
            int index = c - 'a';
            freq1[index]++;
            }
            
        for (int i = 0; i < m; i++) {
            char c=word2.charAt(i);
            int index = c - 'a';
            freq2[index]++;
            }
        //Check whether both strings contain the same characters
        for (int i = 0; i < 26; i++) {
            if ((freq1[i]==0 && freq2[i]>0 )||
            (freq2[i]==0 && freq1[i]>0)) {
            return false;
            }
        }
            // Compare the collections of frequencies
            Arrays.sort(freq1);
            Arrays.sort(freq2);

            return Arrays.equals(freq1, freq2);
    }
}