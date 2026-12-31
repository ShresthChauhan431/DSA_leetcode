class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        left[1] = 2;
        right[n - 1] = 1;
        right[n - 2] = 2;
        int j = 0; 
        int prev = nums[1] - nums[0];
        for(int i = 2; i < nums.length; i++){
            int d = nums[i] - nums[i - 1];
            if(d != prev){
                prev = d;
                left[i] = 2;
            }else{
                left[i] = 1 + left[i - 1];
            }
        }

        prev = nums[n - 1] - nums[n - 2];
        for(int i = n - 3; i >= 0; i--){
            int d= nums[i + 1] - nums[i];
            if(prev != d){
                prev = d;
                right[i] = 2;
            } else{
                right[i] = 1 + right[i + 1];
            }
        }
        int ans = Math.max(right[1] + 1, left[n - 2] + 1);

        for(int i = 1; i < n - 1; i++) {
            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            int diff = nums[i + 1] - nums[i - 1];

            if(diff % 2 != 0) continue;

            int d = diff / 2;
            int l = 1;
            int r = 1;

            if(i >= 2 && nums[i - 1] - nums[i - 2] == d) {
                l = left[i - 1];
            }

            if(i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                r = right[i + 1];
            }
            ans = Math.max(ans, l + 1 + r);
        }

        return ans;
    }
}