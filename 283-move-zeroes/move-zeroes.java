class Solution {
    public void moveZeroes(int[] nums) {
        int j=0; //slow pointer
        for(int i=0;i<nums.length;i++){ //fast pointer
            if(nums[i]!=0){
                //swap non zero with zero
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                j++;
            }
        }
    }
}