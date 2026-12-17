class Solution {
    public int[] constructDistancedSequence(int n) {
        int[] ans = new int[2 * n - 1];
        boolean[] used = new boolean[n + 1];

        solve(ans, used, n, 0);

        return ans;
    }

    private boolean solve(int[] ans, boolean[] used, int n, int index) {
        if (index == ans.length) {
            return true;
        }

        if (ans[index] != 0) {
            return solve(ans, used, n, index + 1);
        }

        for (int num = n; num >= 1; num--) {
            if (used[num]) {
                continue;
            }

            if (num == 1) {
                ans[index] = 1;
                used[1] = true;

                if (solve(ans, used, n, index + 1)) {
                    return true;
                }

                ans[index] = 0;
                used[1] = false;
            } else {
                int secondIndex = index + num;

                if (secondIndex < ans.length && ans[secondIndex] == 0) {
                    ans[index] = num;
                    ans[secondIndex] = num;
                    used[num] = true;

                    if (solve(ans, used, n, index + 1)) {
                        return true;
                    }

                    ans[index] = 0;
                    ans[secondIndex] = 0;
                    used[num] = false;
                }
            }
        }

        return false;
    }
}