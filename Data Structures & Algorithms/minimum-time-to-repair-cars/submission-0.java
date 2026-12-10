
class Solution {
    public long repairCars(int[] ranks, int cars) {
        long low = 1;
        long high = (long) ranks[0] * cars * cars;

        for (int rank : ranks) {
            high = Math.min(high, (long) rank * cars * cars);
        }

        while (low < high) {
            long mid = low + (high - low) / 2;
            long total = 0;

            for (int rank : ranks) {
                total += (long) Math.sqrt(mid / rank);
                
                if (total >= cars) {
                    break;
                }
            }

            if (total >= cars) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}
