class Solution {
    // HashMap<Integer, Integer> map;
    // int[] dp;
    // public int helper(int i, int[] nums){
    //     if(i >= nums.length) return 0;
    //     int notPick = helper(i + 1, nums);
    //     if(dp[i] != -1) return dp[i];
    //     int j = i + 1;
    //     while (j < nums.length && nums[j] <= nums[i] + 2) {
    //         j++;
    //     }
    //     int pick = nums[i] * map.get(nums[i]) + helper(j, nums);
    //     return dp[i] = Math.max(pick, notPick);
    // }
    public long maximumTotalDamage(int[] power) {

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i : power){
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        int n = map.size();
        int k = 0;
        int[] nums = new int[n];
        for(int i: map.keySet()){
            nums[k++] = i;
        }
        Arrays.sort(nums);

        // dp = new int[n];    
        // Arrays.fill(dp, -1);
        // return helper(0, nums);

        long[] dpp = new long[n + 2];

        for(int i = n - 1; i >= 0; i--){
            long notPick = dpp[i + 1];
            int j = i + 1;
            while (j < nums.length && nums[j] <= nums[i] + 2) {
                j++;
            }
            long pick = (long)nums[i] * map.get(nums[i]) + dpp[j];
            dpp[i] = Math.max(pick, notPick);
        }
        
        return dpp[0];
    }
}