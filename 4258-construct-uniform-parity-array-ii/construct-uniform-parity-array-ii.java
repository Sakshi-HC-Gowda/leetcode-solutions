class Solution {
    public boolean uniformArray(int[] nums1) {
        int evenCount = 0;
        int oddCount = 0;
        int minEven = Integer.MAX_VALUE;
        int minOdd = Integer.MAX_VALUE;

        for (int num : nums1) {
            if (num % 2 == 0) {
                evenCount++;
                minEven = Math.min(minEven, num);
            } else {
                oddCount++;
                minOdd = Math.min(minOdd, num);
            }
        }

        // Already uniform
        if (evenCount == 0 || oddCount == 0) {
            return true;
        }

        // Can make all odd iff the smallest odd number is smaller than the smallest even number
        return minOdd < minEven;
    }
}