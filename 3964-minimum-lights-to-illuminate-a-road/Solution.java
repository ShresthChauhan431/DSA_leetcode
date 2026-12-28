class Solution {
    public int minLights(int[] lights) {
        int n = lights.length; 
        int[] diff = new int[n + 1];

        for(int i = 0; i < n ; i++){
            if(lights[i] > 0){
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        boolean[] arr = new boolean[n];
        int curr = 0;
        for(int i = 0; i < n; i++){
            curr += diff[i];
            arr[i] = curr > 0;
        }

        int count = 0; 
        int i = 0; 
        while(i < n){
            if(!arr[i]){
                count++;
                i += 3;
            }else{
                i++;
            }
        }

        return count;
    }
}