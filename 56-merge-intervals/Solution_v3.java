class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> list = new ArrayList<>();
        int j = 0;
        while(j < n){
            int[] curr = intervals[j];
            if(j < n - 1 && curr[1] >= intervals[j + 1][0]){
                int end = intervals[j + 1][1];
                int i = j;
                while(i < n - 1 && intervals[i][1] >= intervals[i + 1][0]){
                    end = Math.max(intervals[i + 1][1], intervals[i][1]);
                    i++;
                }
                j = i;
                list.add(new int[]{curr[0], end});
            }else{
                list.add(curr);
            }
            j++;
        }
        int[][] ans = new int[list.size()][2];
        for(int i = 0; i < list.size(); i++){
            ans[i] = list.get(i);
        }
        return ans;
    }
}