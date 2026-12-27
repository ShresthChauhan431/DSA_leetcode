class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int curr = 0;
        while(curr <= t && x <= 100){
            if(x < 70){
                curr += fastRate;
                t -= fastRate;
            }else{
                curr += slowRate;
                t -= slowRate;
            }
            x++;
        }
        return x;
    }
}