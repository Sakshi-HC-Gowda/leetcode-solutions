class Solution {
public:
    int findKthLargest(vector<int>& nums, int k) {
        int n=nums.size();
        int largest=0;
        sort(nums.begin(), nums.end());
        for(int i=0;i<n;i++){
            largest= nums[n-k];
        }
        return largest;
    }
};