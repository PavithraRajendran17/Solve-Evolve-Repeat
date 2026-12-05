class Solution {
    public int[] rearrangeArray(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;
        int[] result = new int[n];

        int j = 0;

        for (int i = 0; i < n; i += 2) {
            result[i] = nums[j++];
        }

        for (int i = 1; i < n; i += 2) {
            result[i] = nums[j++];
        }

        return result;
    }
}