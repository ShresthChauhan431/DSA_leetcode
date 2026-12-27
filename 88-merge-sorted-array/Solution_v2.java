class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = 0, j = 0; 
        int k = nums1.length - 1;
        while(i < m && j < n){
            if(nums1[i] < nums2[j]){
                nums1[k--] = nums1[i];
                i++;
            }else{
                nums1[k--] = nums2[j];
                j++;
            }
        }
        while(i < m){
            nums1[k--] = nums1[i];
            i++;
        }
        while(j < n){
            nums1[k--] = nums2[j];
            j++;
        }
        i = 0;
        j = n + m - 1;
        while(i < j){
            int temp = nums1[i];
            nums1[i] = nums1[j];
            nums1[j] = temp;
            i++;
            j--;
        }
    }
}