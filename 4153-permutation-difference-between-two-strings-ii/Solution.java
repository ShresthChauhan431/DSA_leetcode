class Solution {
    public long findPermutationDifference(String s, String t) {
        List<List<Integer>> list1 = new ArrayList<>();
        List<List<Integer>> list2 = new ArrayList<>();
        for(int i = 0; i < 26; i++){
            list1.add(new ArrayList<>());
            list2.add(new ArrayList<>());
        }
        for(int i = 0; i < s.length(); i++){
            list1.get(s.charAt(i) - 'a').add(i);
            list2.get(t.charAt(i) - 'a').add(i);
        }
        long ans = 0;
        for(int i = 0; i < 26; i++){
            for(int j = 0; j < list1.get(i).size(); j++){
                // System.out.println(list1.get(i).get(j) + " " + list2.get(i).get(j));
                ans += Math.abs(list1.get(i).get(j) - list2.get(i).get(j));
            }
        }
        return ans;
    }
}