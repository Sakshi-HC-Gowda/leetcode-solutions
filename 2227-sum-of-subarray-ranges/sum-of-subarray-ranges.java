class Solution {
    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }

    private long sumMin(int[] nums) {
        int n = nums.length;
        long sum = 0;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() &&
                   (i == n || nums[stack.peek()] > nums[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty()
                           ? -1 : stack.peek();

                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sum += count * nums[mid];
            }

            stack.push(i);
        }

        return sum;
    }

    private long sumMax(int[] nums) {
        int n = nums.length;
        long sum = 0;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() &&
                   (i == n || nums[stack.peek()] < nums[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty()
                           ? -1 : stack.peek();

                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sum += count * nums[mid];
            }

            stack.push(i);
        }

        return sum;
    }
}
