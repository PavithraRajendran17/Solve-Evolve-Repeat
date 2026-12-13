
class Solution {
    public int maxWidthRamp(int[] nums) {

        int n = nums.length;
        int[] stack = new int[n];
        int top = -1;

        // Step 1: Build decreasing stack
        for (int i = 0; i < n; i++) {

            if (top == -1 || nums[i] < nums[stack[top]]) {
                stack[++top] = i;
            }
        }

        // Step 2: Find maximum width
        int maxWidth = 0;

        for (int j = n - 1; j >= 0; j--) {

            while (top >= 0 && nums[stack[top]] <= nums[j]) {

                maxWidth = Math.max(maxWidth, j - stack[top]);
                top--;
            }
        }

        return maxWidth;
    }
}
