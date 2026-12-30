class Solution {
    public int longestSubarray(int[] nums) {
        int i = 0;
        int j = 1;
        int n = nums.length;
        int ans = 1;
        int flag = -1;

        while(j < n){
            if (nums[j] < nums[j - 1]) {
                if (flag != -1) {
                    i = flag;
                }
                flag = j;
            }
            if(flag != -1){
                boolean left = flag - 1 == i ||
                    nums[flag - 2] <= nums[flag];

                boolean right = flag == j ||
                    nums[flag - 1] <= nums[flag + 1];

                if(!left && !right){
                    i = flag - 1;
                }
            }
            ans = Math.max(ans, j - i + 1);
            j++;
        }
        return ans;
    }
}