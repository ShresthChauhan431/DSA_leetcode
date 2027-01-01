class Solution {
    public int maxSum(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        // HashMap<Integer, Integer> map1 = new HashMap<>();
        // HashMap<Integer, Integer> map2 = new HashMap<>();
        int[] prefix2 = new int[m + 1];
        int[] prefix1 = new int[n + 1];

        for(int i = 0; i < n; i++){
            // map.put(nums1[1], i);
            prefix1[i + 1] = prefix1[i] + nums1[i];
            
        } 
        for(int i = 0; i < m; i++){
            // map2.put(nums2[1], i);
            prefix2[i + 1] = prefix2[i] + nums2[i];
        }
        List<int[]> list = new ArrayList<>();
        int i = 0; 
        int j = 0;
        while(i < n && j < m){
            if(nums1[i] < nums2[j]){
                i++;
            }else if(nums1[i] > nums2[j]){
                j++;
            }else{
                list.add(new int[]{i, j});
                i++;
                j++;
            }
        }
        if(list.size() == 0){
            return Math.max(prefix1[n], prefix2[m]);
        }
        int k = 0;
        i = list.get(k)[0];
        j = list.get(k++)[1];
        int sum = Math.max(prefix2[j + 1], prefix1[i + 1]);
        while(i < n && j < m){
            if(list.size() > k){
                int x = prefix1[list.get(k)[0] + 1] - prefix1[i + 1];
                int y = prefix2[list.get(k)[1] + 1] - prefix2[j + 1];
                sum += Math.max(x, y);
                i = list.get(k)[0];
                j = list.get(k)[1];
                k++;
            }else{
                int x = prefix1[n] - prefix1[i + 1];
                int y = prefix2[m] - prefix2[j + 1];
                sum += Math.max(x, y);
                i = n;
                j = m;
            }

        }
        return sum;
    }
}