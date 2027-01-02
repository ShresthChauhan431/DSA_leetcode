class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int l = matrix[0][0];
        int n = matrix.length;
        int r = matrix[n - 1][n - 1];
        while(l <= r){
            int mid = l + (r - l) / 2;
            int count = countSmaller(matrix, mid);
            if(count <= k - 1){
                l = mid + 1;
            }else{
                r = mid - 1;
            }
        }
        return r;
    }
    public int countSmaller(int[][] matrix, int k) {
        int n = matrix.length;
        int m = matrix[0].length;
        int r = n - 1;
        int c = 0;
        int count = 0;

        while(r >= 0 && c < m) {
            if(matrix[r][c] < k) {
                count += (r + 1);
                c++;
            }else {
                r--;
            }
        }
        return count;
    }
}