class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set=new HashSet<>();

        for(int num:nums){
            // Number already exists => duplicate found
            if(set.contains(num))
                return true;
            set.add(num);
        }
        return false;
    }
}