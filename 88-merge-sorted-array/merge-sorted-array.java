class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        if (n == 0) {
            return;
        }
        for(int i=0;i<m;i++){

            if(nums1[i]>nums2[0]){

                //Swap
                int temp = nums1[i];
                nums1[i]=nums2[0];
                nums2[0]=temp;

                //Sort nums2 again
                Arrays.sort(nums2);
            }
        }
        //Copy nums2 into nums1
        for(int i=0;i<n;i++){
            nums1[m+i] = nums2[i];
        }
    }
}