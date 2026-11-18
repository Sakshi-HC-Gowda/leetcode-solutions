class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> res=new ArrayList<>();
        if(s==null||words==null||words.length==0)
        return res;

        int wordLen=words[0].length();
        int numWords=words.length;
        int combLen=wordLen*numWords;
        int sLen=s.length();

        //Master hashmap for word frequencies
        HashMap<String,Integer> wordMap=new HashMap<>();
        for(String word:words){
            wordMap.put(word,wordMap.getOrDefault(word,0)+1);
        }
        //Outer loop for offsets
        for(int i=0;i<wordLen;i++){
            int left=i;
            int count=0;
            HashMap<String,Integer> seenMap=new HashMap<>();

            //Inner sliding window stepping by wordLen
            for(int j=i;j<=sLen-wordLen;j+=wordLen){
                String subWord=s.substring(j,j+wordLen);
                
                if(wordMap.containsKey(subWord)){
                    seenMap.put(subWord,seenMap.getOrDefault(subWord,0)+1);
                    count++;

                    //if we have more of a word than allowed ,slide 'left' forward
                    while(seenMap.get(subWord)>wordMap.get(subWord)){
                        String leftWord=s.substring(left,left+wordLen);
                        seenMap.put(leftWord,seenMap.get(leftWord)-1);
                        left+=wordLen;
                        count--;
                    }
                    // If the count matches the total number of words, we found a valid index
                    if (count == numWords) {
                        res.add(left);
                        // Shift left to look for the next match
                        String leftWord = s.substring(left, left + wordLen);
                        seenMap.put(leftWord, seenMap.get(leftWord) - 1);
                        left += wordLen;
                        count--;
                    }
                } else {
                    // Reset if the word is not in words array
                    seenMap.clear();
                    count = 0;
                    left = j + wordLen;
                }
            }
        }
        return res;
    }
}