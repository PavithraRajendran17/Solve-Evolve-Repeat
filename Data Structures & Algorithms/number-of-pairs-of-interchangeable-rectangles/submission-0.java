
class Solution {
    public long interchangeableRectangles(int[][] rectangles) {
        HashMap<String, Long> map = new HashMap<>();
        long count = 0;

        for (int[] r : rectangles) {
            int gcd = gcd(r[0], r[1]);

            int w = r[0] / gcd;
            int h = r[1] / gcd;

            String ratio = w + ":" + h;

            count += map.getOrDefault(ratio, 0L);

            map.put(ratio, map.getOrDefault(ratio, 0L) + 1);
        }

        return count;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
