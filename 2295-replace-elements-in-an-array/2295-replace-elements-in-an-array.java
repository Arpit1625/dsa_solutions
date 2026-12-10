class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> valueToIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            valueToIndex.put(nums[i], i);
        }
        for (int[] op : operations) {
            int oldValue = op[0], newValue = op[1];
            int index = valueToIndex.get(oldValue);
            nums[index] = newValue;
            valueToIndex.remove(oldValue);
            valueToIndex.put(newValue, index);
        }
        return nums;
    }
}