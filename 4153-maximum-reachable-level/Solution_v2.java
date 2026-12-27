class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int curr = 0;
        while(x <= 100){
            if(x < 70){
                curr += fastRate;
            }else{
                curr += slowRate;
            }
            if(curr <= t)
                x++;
            else break;
        }
        return x;
    }
}