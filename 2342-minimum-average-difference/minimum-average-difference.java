class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n];
        prefixSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }

        long totalSum = prefixSum[n - 1];
        long minDiff = Long.MAX_VALUE;
        int bestIndex = 0;

        for (int i = 0; i < n; i++) {
            long leftAvg = prefixSum[i] / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : (totalSum - prefixSum[i]) / (n - i - 1);
            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                bestIndex = i;
            }
        }

        return bestIndex;
    }
}