class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        Stack<Integer> stack = new Stack<>();
        long sumMax = 0;
        long sumMin = 0;
        for (int right = 0; right <= n; right++) {
            while (!stack.isEmpty() && (right == n || nums[stack.peek()] < nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                sumMax += (long)nums[mid] * (right - mid) * (mid - left);
            }
            stack.push(right);
        }
        stack.clear();
        for (int right = 0; right <= n; right++) {
            while (!stack.isEmpty() && (right == n || nums[stack.peek()] > nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                sumMin += (long)nums[mid] * (right - mid) * (mid - left);
            }
            stack.push(right);
        }
        return sumMax - sumMin;
    }
}