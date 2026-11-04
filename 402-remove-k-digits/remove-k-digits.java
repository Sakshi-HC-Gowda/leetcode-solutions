class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> stack = new Stack<>();

        for (char digit : num.toCharArray()) {

            while (!stack.isEmpty() &&
                   k > 0 &&
                   stack.peek() > digit) {

                stack.pop();
                k--;
            }

            stack.push(digit);
        }

        // If removals are still remaining
        while (k > 0) {
            stack.pop();
            k--;
        }

        // Build the result
        StringBuilder result = new StringBuilder();

        for (char digit : stack) {
            result.append(digit);
        }

        // Remove leading zeroes
        while (result.length() > 0 &&
               result.charAt(0) == '0') {

            result.deleteCharAt(0);
        }

        // If nothing remains
        if (result.length() == 0) {
            return "0";
        }

        return result.toString();
    }
}
