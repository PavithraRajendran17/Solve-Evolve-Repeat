class Solution {
    public long countBadPairs(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        long good = 0;
        long total = (long) nums.length * (nums.length - 1) / 2;

        for (int i = 0; i < nums.length; i++) {
            int key = nums[i] - i;
            good += map.getOrDefault(key, 0);
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        return total - good;
    }
}