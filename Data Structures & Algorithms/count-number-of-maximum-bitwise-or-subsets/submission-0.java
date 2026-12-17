class Solution {
    public int countMaxOrSubsets(int[] nums) {
        int maxOr = 0;

        for (int num : nums) {
            maxOr |= num;
        }

        return count(nums, 0, 0, maxOr);
    }

    private int count(int[] nums, int index, int currentOr, int maxOr) {
        if (index == nums.length) {
            return currentOr == maxOr ? 1 : 0;
        }

        int include = count(nums, index + 1, currentOr | nums[index], maxOr);
        int exclude = count(nums, index + 1, currentOr, maxOr);

        return include + exclude;
    }
}