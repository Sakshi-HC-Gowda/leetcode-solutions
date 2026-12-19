class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String result="";

        for(int i=0;i<words.length;i++){
            result+=words[i];
            if(s.equals(result)){
            return true;
        }
        if (result.length() > s.length()) {
            return false;
            }
        }
            return false;
        }
        
    }
