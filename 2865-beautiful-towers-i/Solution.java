class Solution {
    public long maximumSumOfHeights(int[] heights) {
        int n = heights.length;
        long ans = Long.MAX_VALUE;

        for(int i = 0; i < n; i++){
            long sum = 0;
            int min = heights[i];
            int j = i - 1;

            while(j >= 0){
                if(min < heights[j])
                    sum += heights[j] - min;
                else
                    min = heights[j];
                j--;
            }

            j = i + 1;
            min = heights[i];

            while(j < n){
                if(min < heights[j])
                    sum += heights[j] - min;
                else
                    min = heights[j];
                j++;
            }
            
            ans = Math.min(ans, sum);
        }

        long sum = 0;
        for(int i : heights){
            sum += i;
        }

        return sum - ans;
    }
}