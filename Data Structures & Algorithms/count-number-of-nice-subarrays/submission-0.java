class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int count = 0;
        int left = 0;
        int odd = 0;
        int result = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] % 2 != 0) {
                odd++;
                count = 0;
            }

            while (odd == k) {
                if (nums[left] % 2 != 0) {
                    odd--;
                }
                left++;
                count++;
            }

            result += count;
        }

        return result;
    }
}