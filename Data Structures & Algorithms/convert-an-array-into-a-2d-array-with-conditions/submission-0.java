class Solution {
    public int[][] findMatrix(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();

        for (int num : nums) {
            boolean added = false;

            for (List<Integer> row : list) {
                if (!row.contains(num)) {
                    row.add(num);
                    added = true;
                    break;
                }
            }

            if (!added) {
                List<Integer> row = new ArrayList<>();
                row.add(num);
                list.add(row);
            }
        }

        int[][] result = new int[list.size()][];

        for (int i = 0; i < list.size(); i++) {
            result[i] = new int[list.get(i).size()];

            for (int j = 0; j < list.get(i).size(); j++) {
                result[i][j] = list.get(i).get(j);
            }
        }

        return result;
    }
}