class Solution {
    public int deleteAndEarn(int[] nums) {
        Arrays.sort(nums);
        int[] dp = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int sum = 0;
            int k = i;
            while (k < nums.length && nums[k] == nums[i]) {
                sum += nums[k];
                k++;
            }

            int bestPrev = 0;
            for (int j = i - 1; j >= 0; j--) {
                if (nums[j] != nums[i] - 1) {
                    bestPrev = Math.max(bestPrev, dp[j]);
                }
            }

            dp[i] = sum + bestPrev;
        }

        int m = 0;
        for (int i = 0; i < nums.length; i++) {
            if (dp[i] > m) {
                m = dp[i];
            }
        }
        return m;
    }
}