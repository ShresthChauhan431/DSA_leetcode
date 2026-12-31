class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer, Integer> map = new HashMap<>(); 
        for(int[] i: edges){
            map.put(i[0], map.getOrDefault(i[0], 0) + 1);
            map.put(i[1], map.getOrDefault(i[1], 0) + 1);
        }
        int n = map.size();
        for(int i: map.keySet()){
            if(map.get(i) == n - 1) return i;
        }
        return -1;
    }
}