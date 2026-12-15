class Solution {

    int count = 0;

    public int beautifulSubsets(int[] nums, int k) {
        backtrack(nums, k, 0, new ArrayList<>());
        return count;
    }

    void backtrack(int[] nums, int k, int index,
                   ArrayList<Integer> list) {

        if (index == nums.length) {
            if (!list.isEmpty()) {
                count++;
            }
            return;
        }
        backtrack(nums, k, index + 1, list);
        boolean valid = true;

        for (int num : list) {
            if (Math.abs(num - nums[index]) == k) {
                valid = false;
                break;
            }
        }

        if (valid) {
            list.add(nums[index]);

            backtrack(nums, k, index + 1, list);

            list.remove(list.size() - 1);
        }
    }
}