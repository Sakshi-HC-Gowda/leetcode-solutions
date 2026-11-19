class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0) return 0;
        Arrays.sort(nums);
        int longest=1;
        int currStreak=1;

        for(int i=1;i<nums.length;i++){
            //checking duplicate
            if(nums[i]==nums[i-1]){
                continue;
            }
            //checking consecutive
            if(nums[i]==nums[i-1]+1){
                currStreak++;
            }else{
                longest=Math.max(longest,currStreak);
                currStreak=1;
            }
        }
        return Math.max(longest, currStreak);
    }
}