class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            int current=nums[i];
            int required=target-current;
            if(map.containsKey(required))
            {
                // Pair found: return indices of required number and current number
                return new int[] {map.get(required),i};
            }
            // Store current number and its index in HashMap
            map.put(nums[i],i);
        }
        // No valid pair found that adds up to the target
       return new int[]{-1,-1};
    }
}