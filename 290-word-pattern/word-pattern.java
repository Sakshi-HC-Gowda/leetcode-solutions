class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");

        if (pattern.length() != words.length)
            return false;

        Map<Character, String> mp = new HashMap<>();
        Map<String, Character> used = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String w = words[i];

            if (mp.containsKey(c) && !mp.get(c).equals(w))
                return false;

            if (used.containsKey(w) && used.get(w) != c)
                return false;

            mp.put(c, w);
            used.put(w, c);
        }

        return true;
    }
}