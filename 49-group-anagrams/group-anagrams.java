class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String word : strs) {
            int[] freq = new int[26];

            // Count the frequency of each character
            for (char ch : word.toCharArray()) {
                freq[ch - 'a']++;
            }

            // Convert the frequency array into a common key
            String key = Arrays.toString(freq);

            // Create a list if this key appears for the first time
            map.putIfAbsent(key, new ArrayList<>());

            // Add the word to its anagram group
            map.get(key).add(word);
        }

        return new ArrayList<>(map.values());
    }
}
