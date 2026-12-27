class Solution {
    public long findPermutationDifference(String s, String t) {
        Map<Character, List<Integer>> map1 = new HashMap<>();
        Map<Character, List<Integer>> map2 = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);
            if(!map1.containsKey(c1)){
                map1.put(c1, new ArrayList<>());
            }
            if(!map2.containsKey(c2)){
                map2.put(c2, new ArrayList<>());
            }
            map1.get(c1).add(i);
            map2.get(c2).add(i);
        }

        long ans = 0;
        for(char c = 'a'; c <= 'z'; c++){
            if(map1.containsKey(c)){
                for(int i = 0; i < map1.get(c).size(); i++){
                    ans += Math.abs(map1.get(c).get(i) - map2.get(c).get(i));
                }
            }
        }
        return ans;
    }
}